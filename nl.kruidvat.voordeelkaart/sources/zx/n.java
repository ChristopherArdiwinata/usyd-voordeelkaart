package zx;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: Regexp.java */
/* JADX INFO: loaded from: classes4.dex */
class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final n[] f93788j = new n[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f93789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f93790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    n[] f93791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f93792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f93793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f93794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f93795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f93796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map<String, Integer> f93797i;

    /* JADX INFO: compiled from: Regexp.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93798a;

        static {
            int[] iArr = new int[b.values().length];
            f93798a = iArr;
            try {
                iArr[b.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93798a[b.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93798a[b.QUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93798a[b.REPEAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93798a[b.NO_MATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93798a[b.EMPTY_MATCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93798a[b.CONCAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93798a[b.ALTERNATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93798a[b.LITERAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93798a[b.ANY_CHAR_NOT_NL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93798a[b.ANY_CHAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93798a[b.CAPTURE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93798a[b.BEGIN_TEXT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93798a[b.END_TEXT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93798a[b.BEGIN_LINE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93798a[b.END_LINE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93798a[b.WORD_BOUNDARY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f93798a[b.NO_WORD_BOUNDARY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f93798a[b.CHAR_CLASS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    /* JADX INFO: compiled from: Regexp.java */
    enum b {
        NO_MATCH,
        EMPTY_MATCH,
        LITERAL,
        CHAR_CLASS,
        ANY_CHAR_NOT_NL,
        ANY_CHAR,
        BEGIN_LINE,
        END_LINE,
        BEGIN_TEXT,
        END_TEXT,
        WORD_BOUNDARY,
        NO_WORD_BOUNDARY,
        CAPTURE,
        STAR,
        PLUS,
        QUEST,
        REPEAT,
        CONCAT,
        ALTERNATE,
        LEFT_PAREN,
        VERTICAL_BAR;

        boolean a() {
            return ordinal() >= LEFT_PAREN.ordinal();
        }
    }

    n(b bVar) {
        this.f93789a = bVar;
    }

    private void a(StringBuilder sb2) {
        int[] iArr = a.f93798a;
        int i11 = 0;
        switch (iArr[this.f93789a.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                n nVar = this.f93791c[0];
                if (nVar.f93789a.ordinal() > b.CAPTURE.ordinal() || (nVar.f93789a == b.LITERAL && nVar.f93792d.length > 1)) {
                    sb2.append("(?:");
                    nVar.a(sb2);
                    sb2.append(')');
                } else {
                    nVar.a(sb2);
                }
                int i12 = iArr[this.f93789a.ordinal()];
                if (i12 == 1) {
                    sb2.append('*');
                } else if (i12 == 2) {
                    sb2.append('+');
                } else if (i12 == 3) {
                    sb2.append('?');
                } else if (i12 == 4) {
                    sb2.append('{');
                    sb2.append(this.f93793e);
                    if (this.f93793e != this.f93794f) {
                        sb2.append(',');
                        int i13 = this.f93794f;
                        if (i13 >= 0) {
                            sb2.append(i13);
                        }
                    }
                    sb2.append('}');
                }
                if ((this.f93790b & 32) != 0) {
                    sb2.append('?');
                }
                break;
            case 5:
                sb2.append("[^\\x00-\\x{10FFFF}]");
                break;
            case 6:
                sb2.append("(?:)");
                break;
            case 7:
                n[] nVarArr = this.f93791c;
                int length = nVarArr.length;
                while (i11 < length) {
                    n nVar2 = nVarArr[i11];
                    if (nVar2.f93789a == b.ALTERNATE) {
                        sb2.append("(?:");
                        nVar2.a(sb2);
                        sb2.append(')');
                    } else {
                        nVar2.a(sb2);
                    }
                    i11++;
                }
                break;
            case 8:
                n[] nVarArr2 = this.f93791c;
                int length2 = nVarArr2.length;
                String str = "";
                while (i11 < length2) {
                    n nVar3 = nVarArr2[i11];
                    sb2.append(str);
                    nVar3.a(sb2);
                    i11++;
                    str = "|";
                }
                break;
            case 9:
                if ((this.f93790b & 1) != 0) {
                    sb2.append("(?i:");
                }
                int[] iArr2 = this.f93792d;
                int length3 = iArr2.length;
                while (i11 < length3) {
                    r.b(sb2, iArr2[i11]);
                    i11++;
                }
                if ((this.f93790b & 1) != 0) {
                    sb2.append(')');
                }
                break;
            case 10:
                sb2.append("(?-s:.)");
                break;
            case 11:
                sb2.append("(?s:.)");
                break;
            case 12:
                String str2 = this.f93796h;
                if (str2 == null || str2.isEmpty()) {
                    sb2.append('(');
                } else {
                    sb2.append("(?P<");
                    sb2.append(this.f93796h);
                    sb2.append(">");
                }
                n nVar4 = this.f93791c[0];
                if (nVar4.f93789a != b.EMPTY_MATCH) {
                    nVar4.a(sb2);
                }
                sb2.append(')');
                break;
            case 13:
                sb2.append("\\A");
                break;
            case 14:
                if ((this.f93790b & 256) == 0) {
                    sb2.append("\\z");
                } else {
                    sb2.append("(?-m:$)");
                }
                break;
            case 15:
                sb2.append('^');
                break;
            case 16:
                sb2.append('$');
                break;
            case 17:
                sb2.append("\\b");
                break;
            case 18:
                sb2.append("\\B");
                break;
            case 19:
                if (this.f93792d.length % 2 == 0) {
                    sb2.append('[');
                    int[] iArr3 = this.f93792d;
                    if (iArr3.length == 0) {
                        sb2.append("^\\x00-\\x{10FFFF}");
                    } else if (iArr3[0] == 0 && iArr3[iArr3.length - 1] == 1114111) {
                        sb2.append('^');
                        int i14 = 1;
                        while (true) {
                            int[] iArr4 = this.f93792d;
                            if (i14 < iArr4.length - 1) {
                                int i15 = iArr4[i14] + 1;
                                int i16 = iArr4[i14 + 1] - 1;
                                c(sb2, i15);
                                r.b(sb2, i15);
                                if (i15 != i16) {
                                    sb2.append('-');
                                    c(sb2, i16);
                                    r.b(sb2, i16);
                                }
                                i14 += 2;
                            }
                        }
                    } else {
                        while (true) {
                            int[] iArr5 = this.f93792d;
                            if (i11 < iArr5.length) {
                                int i17 = iArr5[i11];
                                int i18 = iArr5[i11 + 1];
                                c(sb2, i17);
                                r.b(sb2, i17);
                                if (i17 != i18) {
                                    sb2.append('-');
                                    c(sb2, i18);
                                    r.b(sb2, i18);
                                }
                                i11 += 2;
                            }
                        }
                    }
                    sb2.append(']');
                } else {
                    sb2.append("[invalid char class]");
                }
                break;
            default:
                sb2.append(this.f93789a);
                break;
        }
    }

    private static void c(StringBuilder sb2, int i11) {
        if (i11 == 45) {
            sb2.append('\\');
        }
    }

    int b() {
        int i11 = this.f93789a == b.CAPTURE ? this.f93795g : 0;
        n[] nVarArr = this.f93791c;
        if (nVarArr != null) {
            for (n nVar : nVarArr) {
                int iB = nVar.b();
                if (i11 < iB) {
                    i11 = iB;
                }
            }
        }
        return i11;
    }

    void d() {
        this.f93790b = 0;
        this.f93791c = f93788j;
        this.f93792d = null;
        this.f93794f = 0;
        this.f93793e = 0;
        this.f93795g = 0;
        this.f93796h = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r6) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.n.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i11;
        int iDeepHashCode;
        int iHashCode3 = this.f93789a.hashCode();
        int i12 = a.f93798a[this.f93789a.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            iHashCode = (this.f93790b & 32) * 31;
            iHashCode2 = this.f93791c[0].hashCode();
        } else {
            if (i12 != 4) {
                if (i12 != 7 && i12 != 8) {
                    if (i12 == 9) {
                        iDeepHashCode = Arrays.hashCode(this.f93792d);
                    } else if (i12 == 12) {
                        int i13 = this.f93795g * 31;
                        String str = this.f93796h;
                        iHashCode = i13 + ((str != null ? str.hashCode() : 0) * 31);
                        iHashCode2 = this.f93791c[0].hashCode();
                    } else if (i12 != 14) {
                        if (i12 != 19) {
                            return iHashCode3;
                        }
                        iDeepHashCode = Arrays.hashCode(this.f93792d);
                    } else {
                        iDeepHashCode = this.f93790b & 256;
                    }
                    return iHashCode3 + i11;
                }
                iDeepHashCode = Arrays.deepHashCode(this.f93791c);
                i11 = iDeepHashCode * 31;
                return iHashCode3 + i11;
            }
            iHashCode = (this.f93793e * 31) + (this.f93794f * 31);
            iHashCode2 = this.f93791c[0].hashCode();
        }
        i11 = iHashCode + (iHashCode2 * 31);
        return iHashCode3 + i11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        a(sb2);
        return sb2.toString();
    }

    n(n nVar) {
        this.f93789a = nVar.f93789a;
        this.f93790b = nVar.f93790b;
        this.f93791c = nVar.f93791c;
        this.f93792d = nVar.f93792d;
        this.f93793e = nVar.f93793e;
        this.f93794f = nVar.f93794f;
        this.f93795g = nVar.f93795g;
        this.f93796h = nVar.f93796h;
        this.f93797i = nVar.f93797i;
    }
}
