package zx;

/* JADX INFO: compiled from: MachineInput.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class g {

    /* JADX INFO: compiled from: MachineInput.java */
    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharSequence f93741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f93742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f93743c;

        public a(CharSequence charSequence, int i11, int i12) {
            this.f93741a = charSequence;
            this.f93742b = i11;
            this.f93743c = i12;
        }

        private int h(CharSequence charSequence, String str, int i11) {
            return charSequence instanceof String ? ((String) charSequence).indexOf(str, i11) : charSequence instanceof StringBuilder ? ((StringBuilder) charSequence).indexOf(str, i11) : i(charSequence, str, i11);
        }

        private int i(CharSequence charSequence, String str, int i11) {
            if (i11 >= charSequence.length()) {
                return str.isEmpty() ? 0 : -1;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            if (str.isEmpty()) {
                return i11;
            }
            char cCharAt = str.charAt(0);
            int length = charSequence.length() - str.length();
            while (i11 <= length) {
                if (charSequence.charAt(i11) != cCharAt) {
                    do {
                        i11++;
                        if (i11 > length) {
                            break;
                        }
                    } while (charSequence.charAt(i11) != cCharAt);
                }
                if (i11 <= length) {
                    int i12 = i11 + 1;
                    int length2 = (str.length() + i12) - 1;
                    for (int i13 = 1; i12 < length2 && charSequence.charAt(i12) == str.charAt(i13); i13++) {
                        i12++;
                    }
                    if (i12 == length2) {
                        return i11;
                    }
                }
                i11++;
            }
            return -1;
        }

        @Override // zx.g
        boolean a() {
            return true;
        }

        @Override // zx.g
        int b(int i11) {
            int i12 = i11 + this.f93742b;
            return r.a((i12 <= 0 || i12 > this.f93741a.length()) ? -1 : Character.codePointBefore(this.f93741a, i12), i12 < this.f93741a.length() ? Character.codePointAt(this.f93741a, i12) : -1);
        }

        @Override // zx.g
        int c() {
            return this.f93743c;
        }

        @Override // zx.g
        int f(m mVar, int i11) {
            int i12 = i11 + this.f93742b;
            int iH = h(this.f93741a, mVar.f93782f, i12);
            return iH < 0 ? iH : iH - i12;
        }

        @Override // zx.g
        int g(int i11) {
            int i12 = i11 + this.f93742b;
            if (i12 >= this.f93743c) {
                return -8;
            }
            int iCodePointAt = Character.codePointAt(this.f93741a, i12);
            return Character.charCount(iCodePointAt) | (iCodePointAt << 3);
        }
    }

    /* JADX INFO: compiled from: MachineInput.java */
    private static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f93744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f93745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f93746c;

        b(byte[] bArr, int i11, int i12) {
            if (i12 <= bArr.length) {
                this.f93744a = bArr;
                this.f93745b = i11;
                this.f93746c = i12;
            } else {
                throw new ArrayIndexOutOfBoundsException("end is greater than length: " + i12 + " > " + bArr.length);
            }
        }

        @Override // zx.g
        boolean a() {
            return true;
        }

        @Override // zx.g
        int b(int i11) {
            int iG;
            int i12 = this.f93745b;
            int i13 = i11 + i12;
            if (i13 <= i12 || i13 > this.f93746c) {
                iG = -1;
            } else {
                int i14 = i13 - 2;
                iG = this.f93744a[i13 - 1];
                if (iG >= 128) {
                    int i15 = i13 - 4;
                    if (i15 >= i12) {
                        i12 = i15;
                    }
                    while (i14 >= i12 && (this.f93744a[i14] & 192) == 128) {
                        i14--;
                    }
                    int i16 = this.f93745b;
                    if (i14 < i16) {
                        i14 = i16;
                    }
                    iG = g(i14) >> 3;
                }
            }
            return r.a(iG, i13 < this.f93746c ? g(i13) >> 3 : -1);
        }

        @Override // zx.g
        int c() {
            return this.f93746c;
        }

        @Override // zx.g
        int f(m mVar, int i11) {
            int i12 = i11 + this.f93745b;
            int iC = r.c(this.f93744a, mVar.f93783g, i12);
            return iC < 0 ? iC : iC - i12;
        }

        @Override // zx.g
        int g(int i11) {
            int i12 = i11 + this.f93745b;
            int i13 = this.f93746c;
            if (i12 >= i13) {
                return -8;
            }
            byte[] bArr = this.f93744a;
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            int i15 = b11 & 255;
            if ((b11 & 128) == 0) {
                return (i15 << 3) | 1;
            }
            if ((b11 & 224) == 192) {
                int i16 = b11 & 31;
                if (i14 >= i13) {
                    return -8;
                }
                return (((i16 << 6) | (bArr[i14] & 63)) << 3) | 2;
            }
            if ((b11 & 240) == 224) {
                int i17 = b11 & 15;
                int i18 = i12 + 2;
                if (i18 >= i13) {
                    return -8;
                }
                return (((bArr[i18] & 63) | (((i17 << 6) | (bArr[i14] & 63)) << 6)) << 3) | 3;
            }
            int i19 = b11 & 7;
            if (i12 + 3 >= i13) {
                return -8;
            }
            return (((bArr[i12 + 3] & 63) | (((((i19 << 6) | (bArr[i14] & 63)) << 6) | (bArr[i12 + 2] & 63)) << 6)) << 3) | 4;
        }
    }

    g() {
    }

    static g d(CharSequence charSequence, int i11, int i12) {
        return new a(charSequence, i11, i12);
    }

    static g e(byte[] bArr, int i11, int i12) {
        return new b(bArr, i11, i12);
    }

    abstract boolean a();

    abstract int b(int i11);

    abstract int c();

    abstract int f(m mVar, int i11);

    abstract int g(int i11);
}
