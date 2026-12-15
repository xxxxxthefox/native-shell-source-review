package com.native.client;

import android.app.DialogFragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBannedAccount extends DialogFragment {
    public static final String FRAGMENT_TAG = "banned_window";
    private String TAG = "FragmentBannedAccount";
    private Bundle mArgs = null;
    private TextView mTextPunishmentType = null;
    private TextView mTextReviewed = null;
    private TextView mTextModNote = null;
    private TextView mTextBannedLength = null;
    private TextView mTextAppeals = null;
    private TextView mTextGuidelines = null;
    private TextView mTextClose = null;
    private TextView mTextFirstLine = null;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, getTheme());
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_banned_account, container, false);
        if (NativeSettings.isPhone()) {
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
            LinearLayout topContainer = (LinearLayout) view.findViewById(R.id.fragment_banned_account_background);
            topContainer.setLayoutParams(params);
            LinearLayout.LayoutParams paramsFill = new LinearLayout.LayoutParams(-1, -2);
            LinearLayout headerContainer = (LinearLayout) view.findViewById(R.id.fragment_banned_account_header);
            headerContainer.setLayoutParams(paramsFill);
            LinearLayout tableContainer = (LinearLayout) view.findViewById(R.id.fragment_banned_account_table);
            tableContainer.setLayoutParams(params);
        }
        this.mTextPunishmentType = (TextView) view.findViewById(R.id.tvPunishmentType);
        this.mTextModNote = (TextView) view.findViewById(R.id.tvModeratorNote);
        this.mTextReviewed = (TextView) view.findViewById(R.id.tvReviewed);
        this.mTextBannedLength = (TextView) view.findViewById(R.id.tvBannedLength);
        this.mTextClose = (TextView) view.findViewById(R.id.tvCloseButton);
        this.mTextFirstLine = (TextView) view.findViewById(R.id.tvFirstLine);
        this.mTextClose.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentBannedAccount.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentBannedAccount.this.closeDialog();
            }
        });
        this.mTextGuidelines = (TextView) view.findViewById(R.id.tvCommunityGuidelines);
        Utils.makeTextViewHtml(getActivity(), this.mTextGuidelines, getString(R.string.BannedGuidelines));
        this.mTextAppeals = (TextView) view.findViewById(R.id.tvAppeals);
        Utils.makeTextViewHtml(getActivity(), this.mTextAppeals, getString(R.string.BannedAppeals));
        this.mArgs = getArguments();
        if (this.mArgs != null) {
            boolean isWarned = false;
            boolean isDeleted = false;
            String punishmentType = this.mArgs.getString("PunishmentType");
            int numDays = 0;
            switch (punishmentType) {
                case "Ban 1 Days":
                    this.mTextPunishmentType.setText(R.string.Banned1Day);
                    numDays = 1;
                    break;
                case "Ban 3 Days":
                    this.mTextPunishmentType.setText(R.string.Banned3Day);
                    numDays = 3;
                    break;
                case "Ban 7 Days":
                    this.mTextPunishmentType.setText(R.string.Banned7Day);
                    numDays = 7;
                    break;
                case "Ban 14 Days":
                    this.mTextPunishmentType.setText(R.string.Banned14Day);
                    numDays = 14;
                    break;
                case "Warn":
                    this.mTextPunishmentType.setText(R.string.BannedWarning);
                    isWarned = true;
                    break;
                case "Delete":
                    this.mTextPunishmentType.setText(R.string.BannedDelete);
                    isDeleted = true;
                    break;
                default:
                    this.mTextPunishmentType.setText(R.string.BannedDefault);
                    break;
            }
            this.mTextReviewed.setText(String.format(getResources().getString(R.string.BannedReviewed), this.mArgs.getString("ReviewDate", "Date Unknown")));
            this.mTextModNote.setText(String.format(getResources().getString(R.string.BannedModeratorNote), this.mArgs.getString("ModeratorNote", "No message.")));
            if (!isWarned && !isDeleted) {
                this.mTextBannedLength.setText(String.format(getResources().getString(R.string.BannedLengthAndEndDate), Integer.valueOf(numDays), this.mArgs.getString("EndDate", "then.")));
            } else if (isWarned) {
                this.mTextAppeals.setVisibility(8);
                Utils.makeTextViewHtml(getActivity(), this.mTextBannedLength, getResources().getString(R.string.BannedWarningInstructions));
            } else if (isDeleted) {
                this.mTextGuidelines.setVisibility(8);
                this.mTextBannedLength.setText(R.string.BannedDeletedMessage);
                this.mTextFirstLine.setText(R.string.BannedDeletedFirstLine);
            }
        }
        return view;
    }

    public void closeDialog() {
        getActivity().getFragmentManager().beginTransaction().remove(this).commit();
    }
}
