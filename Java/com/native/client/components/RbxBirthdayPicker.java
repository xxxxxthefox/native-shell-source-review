package com.native.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.native.client.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RbxBirthdayPicker extends LinearLayout {
    public static final int NEUTRAL = -1;
    public final String TAG;
    private ArrayList<Integer> allDays;
    private ArrayList<Integer> allMonths;
    private ArrayList<Integer> allYears;
    private int colorRbxGray2;
    private int colorRbxTextLight;
    private LinearLayout mContainer;
    private int mCurDay;
    private int mCurMonth;
    private int mCurYear;
    private OnRbxDateChanged mDateChangeListener;
    private Spinner mDaySpinner;
    private Spinner mMonthSpinner;
    private Spinner mYearSpinner;
    private HashMap<Integer, String> monthValues;
    private int selectedDay;
    private int selectedMonth;
    private int selectedYear;

    public RbxBirthdayPicker(Context context) {
        super(context);
        this.TAG = "RbxBirthdayPicker";
        this.selectedDay = -1;
        this.selectedMonth = -1;
        this.selectedYear = -1;
        init(context, null);
    }

    public RbxBirthdayPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.TAG = "RbxBirthdayPicker";
        this.selectedDay = -1;
        this.selectedMonth = -1;
        this.selectedYear = -1;
        init(context, attrs);
    }

    private void init(Context c, AttributeSet attrs) {
        LayoutInflater.from(c).inflate(R.layout.rbx_birthday_picker, (ViewGroup) getRootView());
        this.mDaySpinner = (Spinner) findViewById(R.id.rbxBirthdayDaySpinner);
        this.mMonthSpinner = (Spinner) findViewById(R.id.rbxBirthdayMonthSpinner);
        this.mYearSpinner = (Spinner) findViewById(R.id.rbxBirthdayYearSpinner);
        this.mContainer = (LinearLayout) findViewById(R.id.rbxBirthdayContainer);
        this.colorRbxGray2 = getResources().getColor(R.color.RbxGray2);
        this.colorRbxTextLight = getResources().getColor(R.color.RbxTextLight);
        if (attrs != null) {
            RbxFontHelper.setCustomFont((TextView) findViewById(R.id.rbxBirthdayText), c, attrs);
        }
        this.monthValues = new HashMap<>();
        String[] monthDisplayValues = getResources().getStringArray(R.array.MonthArray);
        for (int i = 0; i < monthDisplayValues.length; i++) {
            this.monthValues.put(Integer.valueOf(i), monthDisplayValues[i]);
        }
        Calendar cal = Calendar.getInstance();
        this.mCurYear = cal.get(1);
        this.mCurMonth = cal.get(2);
        this.mCurDay = cal.get(5);
        this.allDays = new ArrayList<>();
        for (int i2 = 1; i2 <= 31; i2++) {
            this.allDays.add(Integer.valueOf(i2));
        }
        this.allYears = getYearList();
        this.allMonths = getMonthList();
        if (!isInEditMode()) {
            ArrayList<Integer> initialDayList = getDayList();
            initialDayList.add(0, -1);
            ArrayList<Integer> initialYearList = getYearList();
            initialYearList.add(0, -1);
            ArrayList<Integer> initialMonthList = getMonthList();
            initialMonthList.add(0, -1);
            setDaySpinner(initialDayList);
            setYearSpinner(initialYearList);
            setMonthSpinner(initialMonthList);
            this.mDaySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.native.client.components.RbxBirthdayPicker.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long l) {
                    boolean isChanged = RbxBirthdayPicker.this.onDaySelected();
                    if (RbxBirthdayPicker.this.mDateChangeListener != null && isChanged) {
                        RbxBirthdayPicker.this.mDateChangeListener.dateChanged(0, RbxBirthdayPicker.this.selectedDay);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
            this.mMonthSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.native.client.components.RbxBirthdayPicker.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long l) {
                    boolean isChanged = RbxBirthdayPicker.this.onMonthSelected();
                    if (RbxBirthdayPicker.this.mDateChangeListener != null && isChanged) {
                        RbxBirthdayPicker.this.mDateChangeListener.dateChanged(1, RbxBirthdayPicker.this.selectedMonth);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
            this.mYearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.native.client.components.RbxBirthdayPicker.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long l) {
                    boolean isChanged = RbxBirthdayPicker.this.onYearSelected();
                    if (RbxBirthdayPicker.this.mDateChangeListener != null && isChanged) {
                        RbxBirthdayPicker.this.mDateChangeListener.dateChanged(2, RbxBirthdayPicker.this.selectedYear);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
        }
    }

    public int getDay() {
        return ((Integer) this.mDaySpinner.getSelectedItem()).intValue();
    }

    public int getMonth() {
        return ((Integer) this.mMonthSpinner.getSelectedItem()).intValue();
    }

    public int getYear() {
        return ((Integer) this.mYearSpinner.getSelectedItem()).intValue();
    }

    public void setError() {
        this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full_error);
    }

    public void clearError() {
        this.mContainer.setBackgroundResource(R.drawable.rbx_bg_gender_full);
    }

    public void setRbxDateChangedListener(OnRbxDateChanged l) {
        this.mDateChangeListener = l;
    }

    public void lock() {
        AlphaAnimation alpha = RbxAnimHelper.lockAnimation(this);
        startAnimation(alpha);
        View.OnTouchListener consumeTouch = new View.OnTouchListener() { // from class: com.native.client.components.RbxBirthdayPicker.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        };
        this.mDaySpinner.setOnTouchListener(consumeTouch);
        this.mMonthSpinner.setOnTouchListener(consumeTouch);
        this.mYearSpinner.setOnTouchListener(consumeTouch);
    }

    public void unlock() {
        AlphaAnimation alpha = RbxAnimHelper.unlockAnimation(this);
        startAnimation(alpha);
        this.mDaySpinner.setOnTouchListener(null);
        this.mMonthSpinner.setOnTouchListener(null);
        this.mYearSpinner.setOnTouchListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onDaySelected() {
        int prevDay = this.selectedDay;
        this.selectedDay = ((Integer) this.mDaySpinner.getSelectedItem()).intValue();
        Integer num = -1;
        if (num.equals(this.mDaySpinner.getItemAtPosition(0)) && this.selectedDay != -1) {
            updateDaySpinner();
        }
        return prevDay != this.selectedDay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onMonthSelected() {
        int prevMonth = this.selectedMonth;
        this.selectedMonth = ((Integer) this.mMonthSpinner.getSelectedItem()).intValue();
        updateDaySpinner();
        Integer num = -1;
        if (num.equals(this.mMonthSpinner.getItemAtPosition(0)) && this.selectedMonth != -1) {
            updateMonthSpinner();
        }
        return prevMonth != this.selectedMonth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onYearSelected() {
        int prevYear = this.selectedYear;
        this.selectedYear = ((Integer) this.mYearSpinner.getSelectedItem()).intValue();
        updateMonthSpinner();
        Integer num = -1;
        if (num.equals(this.mYearSpinner.getItemAtPosition(0)) && this.selectedYear != -1) {
            updateYearSpinner();
        }
        return prevYear != this.selectedYear;
    }

    private void updateDaySpinner() {
        List<Integer> days = getDayList();
        if (this.selectedDay == -1) {
            days.add(0, -1);
        }
        int lastIdx = days.size() - 1;
        int lastDay = days.get(lastIdx).intValue();
        int selectedIdx = days.indexOf(Integer.valueOf(this.selectedDay));
        setDaySpinner(days);
        if (this.selectedDay > lastDay) {
            this.mDaySpinner.setSelection(lastIdx);
        } else if (selectedIdx == -1) {
            this.mDaySpinner.setSelection(0);
        } else {
            this.mDaySpinner.setSelection(selectedIdx);
        }
    }

    private void updateYearSpinner() {
        int selectedIdx = this.allYears.indexOf(Integer.valueOf(this.selectedYear));
        setYearSpinner(this.allYears);
        if (selectedIdx == -1) {
            this.mYearSpinner.setSelection(0);
        } else {
            this.mYearSpinner.setSelection(selectedIdx);
        }
    }

    private void updateMonthSpinner() {
        List<Integer> months;
        if (this.selectedMonth == -1) {
            if (this.selectedYear == this.mCurYear) {
                months = new ArrayList<>(this.allMonths.subList(0, this.mCurMonth + 1));
            } else {
                months = getMonthList();
            }
            months.add(0, -1);
        } else if (this.selectedYear == this.mCurYear) {
            months = this.allMonths.subList(0, this.mCurMonth + 1);
        } else {
            months = this.allMonths;
        }
        int lastIdx = months.size() - 1;
        int lastMonth = months.get(lastIdx).intValue();
        int selectedIdx = months.indexOf(Integer.valueOf(this.selectedMonth));
        setMonthSpinner(months);
        if (this.selectedMonth > lastMonth) {
            this.mMonthSpinner.setSelection(lastIdx);
        } else if (selectedIdx == -1) {
            this.mMonthSpinner.setSelection(0);
        } else {
            this.mMonthSpinner.setSelection(selectedIdx);
        }
    }

    private ArrayList<Integer> getDayList() {
        int numDays = 31;
        if (this.selectedMonth != -1) {
            if (this.mCurYear == this.selectedYear && this.mCurMonth == this.selectedMonth) {
                numDays = this.mCurDay;
            } else {
                numDays = numDaysInMonth(this.selectedMonth);
            }
        }
        ArrayList<Integer> days = new ArrayList<>(this.allDays.subList(0, numDays));
        return days;
    }

    private ArrayList<Integer> getYearList() {
        ArrayList<Integer> years = new ArrayList<>();
        for (int i = this.mCurYear; i >= this.mCurYear - 100; i--) {
            years.add(Integer.valueOf(i));
        }
        return years;
    }

    private ArrayList<Integer> getMonthList() {
        ArrayList<Integer> months = new ArrayList<>();
        for (int i = 0; i <= 11; i++) {
            months.add(Integer.valueOf(i));
        }
        return months;
    }

    private void setDaySpinner(List<Integer> list) {
        NeutralDateArrayAdapter dayAdapter = new NeutralDateArrayAdapter(getContext(), R.layout.rbx_spinner_top, list);
        dayAdapter.setDropDownViewResource(R.layout.rbx_spinner_item);
        dayAdapter.setNeutralText("--");
        this.mDaySpinner.setAdapter((SpinnerAdapter) dayAdapter);
    }

    private void setMonthSpinner(List<Integer> list) {
        NeutralDateArrayAdapter monthAdapter = new NeutralDateArrayAdapter(getContext(), R.layout.rbx_spinner_top, list);
        monthAdapter.setDropDownViewResource(R.layout.rbx_spinner_item);
        monthAdapter.setNeutralText("--");
        monthAdapter.setDisplayValues(this.monthValues);
        this.mMonthSpinner.setAdapter((SpinnerAdapter) monthAdapter);
    }

    private void setYearSpinner(List<Integer> list) {
        NeutralDateArrayAdapter yearAdapter = new NeutralDateArrayAdapter(getContext(), R.layout.rbx_spinner_top, list);
        yearAdapter.setDropDownViewResource(R.layout.rbx_spinner_item);
        yearAdapter.setNeutralText("----");
        this.mYearSpinner.setAdapter((SpinnerAdapter) yearAdapter);
    }

    private int numDaysInMonth(int month) {
        if (month == 1) {
            return 28;
        }
        return (month == 3 || month == 5 || month == 8 || month == 10) ? 30 : 31;
    }

    class NeutralDateArrayAdapter<T> extends ArrayAdapter<T> {
        private HashMap<Integer, String> displayValues;
        private int dropResource;
        private String neutralText;
        private int resource;

        public NeutralDateArrayAdapter(Context context, int resource, List<T> objects) {
            super(context, resource, objects);
            this.displayValues = null;
            this.resource = resource;
        }

        public void setNeutralText(String text) {
            this.neutralText = text;
        }

        public void setDisplayValues(HashMap<Integer, String> values) {
            this.displayValues = values;
        }

        @Override // android.widget.ArrayAdapter
        public void setDropDownViewResource(int resource) {
            super.setDropDownViewResource(resource);
            this.dropResource = resource;
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            T value = getItem(position);
            if (value.equals(-1)) {
                return getNeutralView(position, convertView, parent, this.dropResource);
            }
            if (this.displayValues != null) {
                return getDisplayView(position, convertView, parent, this.dropResource);
            }
            return super.getDropDownView(position, convertView, parent);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            T value = getItem(position);
            if (value.equals(-1)) {
                return getNeutralView(position, convertView, parent, this.resource);
            }
            if (this.displayValues != null) {
                return getDisplayView(position, convertView, parent, this.resource);
            }
            return super.getView(position, convertView, parent);
        }

        private View getNeutralView(int position, View convertView, ViewGroup parent, int resource) {
            View view;
            if (convertView == null) {
                view = LayoutInflater.from(getContext()).inflate(resource, parent, false);
            } else {
                view = convertView;
            }
            ((TextView) view).setText(this.neutralText);
            ((TextView) view).setTextColor(RbxBirthdayPicker.this.colorRbxTextLight);
            return view;
        }

        private View getDisplayView(int position, View convertView, ViewGroup parent, int resource) {
            View view;
            if (convertView == null) {
                view = LayoutInflater.from(getContext()).inflate(resource, parent, false);
            } else {
                view = convertView;
            }
            TextView text = (TextView) view;
            T value = getItem(position);
            String displayVal = this.displayValues.get(value);
            if (value.equals(-1)) {
                text.setText(this.neutralText);
                text.setTextColor(RbxBirthdayPicker.this.colorRbxTextLight);
            } else if (displayVal != null) {
                text.setText(displayVal);
                text.setTextColor(RbxBirthdayPicker.this.colorRbxGray2);
            } else {
                text.setText(value.toString());
                text.setTextColor(RbxBirthdayPicker.this.colorRbxGray2);
            }
            return text;
        }
    }
}
