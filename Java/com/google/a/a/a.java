package com.google.a.a;

import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f440a = new a() { // from class: com.google.a.a.a.1
        @Override // com.google.a.a.a
        public boolean b(char c2) {
            switch (c2) {
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case ' ':
                case 133:
                case 5760:
                case 8232:
                case 8233:
                case 8287:
                case 12288:
                    return true;
                case 8199:
                    return false;
                default:
                    return c2 >= 8192 && c2 <= 8202;
            }
        }

        @Override // com.google.a.a.a
        public String toString() {
            return "CharMatcher.BREAKING_WHITESPACE";
        }
    };
    public static final a b = new b("CharMatcher.ASCII") { // from class: com.google.a.a.a.8
        @Override // com.google.a.a.a
        public boolean b(char c2) {
            return c2 <= 127;
        }
    };
    public static final a c;
    public static final a d;
    public static final a e;
    public static final a f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final a j;
    public static final a k;
    public static final a l;
    public static final a m;
    static final int n;
    public static final a o;

    public abstract boolean b(char c2);

    static {
        char[] charArray = "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".toCharArray();
        char[] cArr = new char[charArray.length];
        for (int i2 = 0; i2 < charArray.length; i2++) {
            cArr[i2] = (char) (charArray[i2] + '\t');
        }
        c = new d("CharMatcher.DIGIT", charArray, cArr);
        d = new a() { // from class: com.google.a.a.a.9
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return Character.isDigit(c2);
            }

            @Override // com.google.a.a.a
            public String toString() {
                return "CharMatcher.JAVA_DIGIT";
            }
        };
        e = new a() { // from class: com.google.a.a.a.10
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return Character.isLetter(c2);
            }

            @Override // com.google.a.a.a
            public String toString() {
                return "CharMatcher.JAVA_LETTER";
            }
        };
        f = new a() { // from class: com.google.a.a.a.11
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return Character.isLetterOrDigit(c2);
            }

            @Override // com.google.a.a.a
            public String toString() {
                return "CharMatcher.JAVA_LETTER_OR_DIGIT";
            }
        };
        g = new a() { // from class: com.google.a.a.a.12
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return Character.isUpperCase(c2);
            }

            @Override // com.google.a.a.a
            public String toString() {
                return "CharMatcher.JAVA_UPPER_CASE";
            }
        };
        h = new a() { // from class: com.google.a.a.a.13
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return Character.isLowerCase(c2);
            }

            @Override // com.google.a.a.a
            public String toString() {
                return "CharMatcher.JAVA_LOWER_CASE";
            }
        };
        i = new b("CharMatcher.JAVA_ISO_CONTROL") { // from class: com.google.a.a.a.14
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return c2 <= 31 || (c2 >= 127 && c2 <= 159);
            }
        };
        j = new d("CharMatcher.INVISIBLE", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u1680\u180e\u2000\u2028\u205f\u2066\u2067\u2068\u2069\u206a\u3000\ud800\ufeff\ufff9\ufffa".toCharArray(), "  \u00ad\u0604\u061c\u06dd\u070f\u1680\u180e\u200f \u2064\u2066\u2067\u2068\u2069\u206f\u3000\uf8ff\ufeff\ufff9\ufffb".toCharArray());
        k = new d("CharMatcher.SINGLE_WIDTH", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        l = new b("CharMatcher.ANY") { // from class: com.google.a.a.a.15
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return true;
            }

            @Override // com.google.a.a.a
            public boolean b(CharSequence charSequence) {
                com.google.a.a.b.a(charSequence);
                return true;
            }

            @Override // com.google.a.a.a
            public a a(a aVar) {
                com.google.a.a.b.a(aVar);
                return this;
            }
        };
        m = new b("CharMatcher.NONE") { // from class: com.google.a.a.a.2
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return false;
            }

            @Override // com.google.a.a.a
            public boolean b(CharSequence charSequence) {
                return charSequence.length() == 0;
            }

            @Override // com.google.a.a.a
            public a a(a aVar) {
                return (a) com.google.a.a.b.a(aVar);
            }
        };
        n = Integer.numberOfLeadingZeros("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".length() - 1);
        o = new b("WHITESPACE") { // from class: com.google.a.a.a.7
            @Override // com.google.a.a.a
            public boolean b(char c2) {
                return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> n) == c2;
            }
        };
    }

    /* JADX INFO: compiled from: IMASDK */
    private static class d extends a {
        private final String p;
        private final char[] q;
        private final char[] r;

        d(String str, char[] cArr, char[] cArr2) {
            this.p = str;
            this.q = cArr;
            this.r = cArr2;
            com.google.a.a.b.a(cArr.length == cArr2.length);
            for (int i = 0; i < cArr.length; i++) {
                com.google.a.a.b.a(cArr[i] <= cArr2[i]);
                if (i + 1 < cArr.length) {
                    com.google.a.a.b.a(cArr2[i] < cArr[i + 1]);
                }
            }
        }

        @Override // com.google.a.a.a
        public boolean b(char c) {
            int iBinarySearch = Arrays.binarySearch(this.q, c);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i = (iBinarySearch ^ (-1)) - 1;
            return i >= 0 && c <= this.r[i];
        }

        @Override // com.google.a.a.a
        public String toString() {
            return this.p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(char c2) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static a a(final char c2) {
        return new AbstractC0014a() { // from class: com.google.a.a.a.3
            @Override // com.google.a.a.a
            public boolean b(char c3) {
                return c3 == c2;
            }

            @Override // com.google.a.a.a
            public a a(a aVar) {
                return aVar.b(c2) ? aVar : super.a(aVar);
            }

            @Override // com.google.a.a.a
            public String toString() {
                String strValueOf = String.valueOf(String.valueOf(a.d(c2)));
                return new StringBuilder(strValueOf.length() + 18).append("CharMatcher.is('").append(strValueOf).append("')").toString();
            }
        };
    }

    public static a a(CharSequence charSequence) {
        switch (charSequence.length()) {
            case 0:
                return m;
            case 1:
                return a(charSequence.charAt(0));
            case 2:
                return b(charSequence.charAt(0), charSequence.charAt(1));
            default:
                final char[] charArray = charSequence.toString().toCharArray();
                Arrays.sort(charArray);
                return new a() { // from class: com.google.a.a.a.4
                    @Override // com.google.a.a.a
                    public boolean b(char c2) {
                        return Arrays.binarySearch(charArray, c2) >= 0;
                    }

                    @Override // com.google.a.a.a
                    public String toString() {
                        StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                        for (char c2 : charArray) {
                            sb.append(a.d(c2));
                        }
                        sb.append("\")");
                        return sb.toString();
                    }
                };
        }
    }

    private static a b(final char c2, final char c3) {
        return new AbstractC0014a() { // from class: com.google.a.a.a.5
            @Override // com.google.a.a.a
            public boolean b(char c4) {
                return c4 == c2 || c4 == c3;
            }

            @Override // com.google.a.a.a
            public String toString() {
                String strValueOf = String.valueOf(String.valueOf(a.d(c2)));
                String strValueOf2 = String.valueOf(String.valueOf(a.d(c3)));
                return new StringBuilder(strValueOf.length() + 21 + strValueOf2.length()).append("CharMatcher.anyOf(\"").append(strValueOf).append(strValueOf2).append("\")").toString();
            }
        };
    }

    public static a a(final char c2, final char c3) {
        com.google.a.a.b.a(c3 >= c2);
        return new AbstractC0014a() { // from class: com.google.a.a.a.6
            @Override // com.google.a.a.a
            public boolean b(char c4) {
                return c2 <= c4 && c4 <= c3;
            }

            @Override // com.google.a.a.a
            public String toString() {
                String strValueOf = String.valueOf(String.valueOf(a.d(c2)));
                String strValueOf2 = String.valueOf(String.valueOf(a.d(c3)));
                return new StringBuilder(strValueOf.length() + 27 + strValueOf2.length()).append("CharMatcher.inRange('").append(strValueOf).append("', '").append(strValueOf2).append("')").toString();
            }
        };
    }

    protected a() {
    }

    public a a(a aVar) {
        return new c(this, aVar);
    }

    /* JADX INFO: compiled from: IMASDK */
    private static class c extends a {
        final a p;
        final a q;

        c(a aVar, a aVar2) {
            this.p = (a) com.google.a.a.b.a(aVar);
            this.q = (a) com.google.a.a.b.a(aVar2);
        }

        @Override // com.google.a.a.a
        public boolean b(char c) {
            return this.p.b(c) || this.q.b(c);
        }

        @Override // com.google.a.a.a
        public String toString() {
            String strValueOf = String.valueOf(String.valueOf(this.p));
            String strValueOf2 = String.valueOf(String.valueOf(this.q));
            return new StringBuilder(strValueOf.length() + 18 + strValueOf2.length()).append("CharMatcher.or(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    /* JADX INFO: renamed from: com.google.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IMASDK */
    static abstract class AbstractC0014a extends a {
        AbstractC0014a() {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    static abstract class b extends AbstractC0014a {
        private final String p;

        b(String str) {
            this.p = (String) com.google.a.a.b.a(str);
        }

        @Override // com.google.a.a.a
        public final String toString() {
            return this.p;
        }
    }

    public boolean b(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!b(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return super.toString();
    }
}
