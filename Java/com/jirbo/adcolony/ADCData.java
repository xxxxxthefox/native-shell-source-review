package com.jirbo.adcolony;

import com.facebook.internal.ServerProtocol;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ADCData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static i f627a = new h();
    static i b = new a();
    static i c = new d();

    static class i {
        i() {
        }

        boolean m() {
            return false;
        }

        boolean f() {
            return false;
        }

        boolean k() {
            return false;
        }

        boolean p() {
            return b_() || c();
        }

        boolean b_() {
            return false;
        }

        boolean c() {
            return false;
        }

        boolean a() {
            return false;
        }

        boolean c_() {
            return false;
        }

        boolean g() {
            return true;
        }

        g n() {
            return null;
        }

        c h() {
            return null;
        }

        String b() {
            return q();
        }

        double d() {
            return 0.0d;
        }

        int e() {
            return 0;
        }

        boolean l() {
            return false;
        }

        public String toString() {
            return q();
        }

        String q() {
            z zVar = new z();
            a(zVar);
            return zVar.toString();
        }

        void a(af afVar) {
        }

        void a(af afVar, String str) {
            if (str != null) {
                afVar.b('\"');
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    switch (cCharAt) {
                        case '\b':
                            afVar.a("\\b");
                            break;
                        case '\t':
                            afVar.a("\\t");
                            break;
                        case '\n':
                            afVar.a("\\n");
                            break;
                        case '\f':
                            afVar.a("\\f");
                            break;
                        case '\r':
                            afVar.a("\\r");
                            break;
                        case '\"':
                            afVar.a("\\\"");
                            break;
                        case '/':
                            afVar.a("\\/");
                            break;
                        case '\\':
                            afVar.a("\\\\");
                            break;
                        default:
                            if (cCharAt >= ' ' && cCharAt <= '~') {
                                afVar.b(cCharAt);
                            } else {
                                afVar.a("\\u");
                                int i2 = cCharAt;
                                for (int i3 = 0; i3 < 4; i3++) {
                                    int i4 = (i2 >> 12) & 15;
                                    i2 <<= 4;
                                    if (i4 <= 9) {
                                        afVar.a(i4);
                                    } else {
                                        afVar.b((char) ((i4 - 10) + 97));
                                    }
                                }
                            }
                            break;
                    }
                }
                afVar.b('\"');
            }
        }
    }

    static class d extends i {
        d() {
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean c_() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        String b() {
            return "null";
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            afVar.a("null");
        }
    }

    static class h extends i {
        h() {
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean a() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        String b() {
            return ServerProtocol.DIALOG_RETURN_SCOPES_TRUE;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        double d() {
            return 1.0d;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        int e() {
            return 1;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean l() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            afVar.a(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        }
    }

    static class a extends i {
        a() {
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean a() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        String b() {
            return "false";
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            afVar.a("false");
        }
    }

    static class g extends i implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HashMap<String, i> f632a = new HashMap<>();
        ArrayList<String> b = new ArrayList<>();

        g() {
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean m() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean g() {
            return this.f632a.size() < 0 || (this.f632a.size() == 1 && this.f632a.get(this.b.get(0)).g());
        }

        @Override // com.jirbo.adcolony.ADCData.i
        g n() {
            return this;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            boolean z;
            int size = this.b.size();
            if (size == 0) {
                afVar.a("{}");
                return;
            }
            if (size == 1 && this.f632a.get(this.b.get(0)).g()) {
                afVar.a("{");
                String str = this.b.get(0);
                i iVar = this.f632a.get(str);
                a(afVar, str);
                afVar.b(':');
                iVar.a(afVar);
                afVar.a("}");
                return;
            }
            afVar.b("{");
            afVar.i += 2;
            int i = 0;
            boolean z2 = true;
            while (i < size) {
                if (z2) {
                    z = false;
                } else {
                    afVar.c(',');
                    z = z2;
                }
                String str2 = this.b.get(i);
                i iVar2 = this.f632a.get(str2);
                a(afVar, str2);
                afVar.b(':');
                if (!iVar2.g()) {
                    afVar.d();
                }
                iVar2.a(afVar);
                i++;
                z2 = z;
            }
            afVar.d();
            afVar.i -= 2;
            afVar.a("}");
        }

        int o() {
            return this.b.size();
        }

        String a(int i) {
            return this.b.get(i);
        }

        boolean a(String str) {
            return this.f632a.containsKey(str);
        }

        g a(String str, g gVar) {
            i iVar = this.f632a.get(str);
            return (iVar == null || !iVar.m()) ? gVar : iVar.n();
        }

        c a(String str, c cVar) {
            i iVar = this.f632a.get(str);
            return (iVar == null || !iVar.f()) ? cVar : iVar.h();
        }

        ArrayList<String> a(String str, ArrayList<String> arrayList) {
            c cVarC = c(str);
            if (cVarC != null) {
                arrayList = new ArrayList<>();
                for (int i = 0; i < cVarC.i(); i++) {
                    String strD = cVarC.d(i);
                    if (strD != null) {
                        arrayList.add(strD);
                    }
                }
            }
            return arrayList;
        }

        String a(String str, String str2) {
            i iVar = this.f632a.get(str);
            return (iVar == null || !iVar.k()) ? str2 : iVar.b();
        }

        double a(String str, double d) {
            i iVar = this.f632a.get(str);
            return (iVar == null || !iVar.p()) ? d : iVar.d();
        }

        int a(String str, int i) {
            i iVar = this.f632a.get(str);
            return (iVar == null || !iVar.p()) ? i : iVar.e();
        }

        boolean a(String str, boolean z) {
            i iVar = this.f632a.get(str);
            if (iVar != null) {
                return (iVar.a() || iVar.k()) ? iVar.l() : z;
            }
            return z;
        }

        g b(String str) {
            g gVarA = a(str, (g) null);
            return gVarA != null ? gVarA : new g();
        }

        c c(String str) {
            c cVarA = a(str, (c) null);
            return cVarA != null ? cVarA : new c();
        }

        ArrayList<String> d(String str) {
            ArrayList<String> arrayListA = a(str, (ArrayList<String>) null);
            return arrayListA == null ? new ArrayList<>() : arrayListA;
        }

        String e(String str) {
            return a(str, "");
        }

        double f(String str) {
            return a(str, 0.0d);
        }

        int g(String str) {
            return a(str, 0);
        }

        boolean h(String str) {
            return a(str, false);
        }

        void a(String str, i iVar) {
            if (!this.f632a.containsKey(str)) {
                this.b.add(str);
            }
            this.f632a.put(str, iVar);
        }

        void b(String str, String str2) {
            a(str, new f(str2));
        }

        void b(String str, double d) {
            a(str, new e(d));
        }

        void b(String str, int i) {
            a(str, new b(i));
        }

        void b(String str, boolean z) {
            a(str, z ? ADCData.f627a : ADCData.b);
        }
    }

    static class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<i> f629a = new ArrayList<>();

        c() {
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean f() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean g() {
            return this.f629a.size() == 0 || (this.f629a.size() == 1 && this.f629a.get(0).g());
        }

        @Override // com.jirbo.adcolony.ADCData.i
        c h() {
            return this;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            boolean z;
            int size = this.f629a.size();
            if (size == 0) {
                afVar.a("[]");
                return;
            }
            if (size == 1 && this.f629a.get(0).g()) {
                afVar.a("[");
                this.f629a.get(0).a(afVar);
                afVar.a("]");
                return;
            }
            afVar.b("[");
            afVar.i += 2;
            int i = 0;
            boolean z2 = true;
            while (i < size) {
                if (z2) {
                    z = false;
                } else {
                    afVar.c(',');
                    z = z2;
                }
                this.f629a.get(i).a(afVar);
                i++;
                z2 = z;
            }
            afVar.d();
            afVar.i -= 2;
            afVar.a("]");
        }

        int i() {
            return this.f629a.size();
        }

        void j() {
            this.f629a.clear();
        }

        c a(i iVar) {
            this.f629a.add(iVar);
            return this;
        }

        c a(String str) {
            a(new f(str));
            return this;
        }

        c a(double d) {
            a(new e(d));
            return this;
        }

        c a(int i) {
            a(new b(i));
            return this;
        }

        c a(boolean z) {
            a(z ? ADCData.f627a : ADCData.b);
            return this;
        }

        c a(c cVar) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < cVar.i()) {
                    a(cVar.f629a.get(i2));
                    i = i2 + 1;
                } else {
                    return this;
                }
            }
        }

        g a(int i, g gVar) {
            i iVar = this.f629a.get(i);
            return (iVar == null || !iVar.m()) ? gVar : iVar.n();
        }

        c a(int i, c cVar) {
            i iVar = this.f629a.get(i);
            return (iVar == null || !iVar.f()) ? cVar : iVar.h();
        }

        String a(int i, String str) {
            i iVar = this.f629a.get(i);
            return (iVar == null || !iVar.k()) ? str : iVar.b();
        }

        double a(int i, double d) {
            i iVar = this.f629a.get(i);
            return (iVar == null || !iVar.p()) ? d : iVar.d();
        }

        int a(int i, int i2) {
            i iVar = this.f629a.get(i);
            return (iVar == null || !iVar.p()) ? i2 : iVar.e();
        }

        boolean a(int i, boolean z) {
            i iVar = this.f629a.get(i);
            if (iVar != null) {
                return (iVar.a() || iVar.k()) ? iVar.l() : z;
            }
            return z;
        }

        g b(int i) {
            g gVarA = a(i, (g) null);
            return gVarA != null ? gVarA : new g();
        }

        c c(int i) {
            c cVarA = a(i, (c) null);
            return cVarA != null ? cVarA : new c();
        }

        String d(int i) {
            return a(i, "");
        }

        double e(int i) {
            return a(i, 0.0d);
        }

        int f(int i) {
            return a(i, 0);
        }

        boolean g(int i) {
            return a(i, false);
        }

        i a_() {
            return this.f629a.remove(this.f629a.size() - 1);
        }
    }

    static class f extends i implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f631a;

        f(String str) {
            this.f631a = str;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean k() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        String b() {
            return this.f631a;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        double d() {
            try {
                return Double.parseDouble(this.f631a);
            } catch (NumberFormatException e) {
                return 0.0d;
            }
        }

        @Override // com.jirbo.adcolony.ADCData.i
        int e() {
            return (int) d();
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean l() {
            String lowerCase = this.f631a.toLowerCase();
            return lowerCase.equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE) || lowerCase.equals("yes");
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            a(afVar, this.f631a);
        }
    }

    static class e extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f630a;

        e(double d) {
            this.f630a = d;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean b_() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        double d() {
            return this.f630a;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        int e() {
            return (int) this.f630a;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            afVar.a(this.f630a);
        }
    }

    static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f628a;

        b(int i) {
            this.f628a = i;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        boolean c() {
            return true;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        double d() {
            return this.f628a;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        int e() {
            return this.f628a;
        }

        @Override // com.jirbo.adcolony.ADCData.i
        void a(af afVar) {
            afVar.a(this.f628a);
        }
    }

    public static void main(String[] args) {
        System.out.println("==== ADCData Test ====");
        g gVar = new g();
        gVar.b("one", 1);
        gVar.b("pi", 3.14d);
        gVar.b("name", "\"Abe Pralle\"");
        gVar.a("list", (i) new c());
        gVar.a("subtable", (i) new g());
        gVar.b("subtable").b("five", 5);
        System.out.println("LIST:" + gVar.c("list"));
        gVar.c("list").a(3);
        System.out.println(gVar);
        System.out.println(gVar.g("one"));
        System.out.println(gVar.f("one"));
        System.out.println(gVar.g("pi"));
        System.out.println(gVar.f("pi"));
        System.out.println(gVar.e("name"));
        System.out.println(gVar.f("name"));
        System.out.println(gVar.g("name"));
        System.out.println(gVar.c("list"));
        System.out.println(gVar.c("list2"));
        System.out.println(gVar.c("subtable"));
        System.out.println(gVar.b("subtable"));
        System.out.println(gVar.b("subtable2"));
        System.out.println(gVar.b("list"));
    }
}
