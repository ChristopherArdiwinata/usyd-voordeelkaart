package jy;

import com.adyen.threeds2.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f42868a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f42869b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, R.styleable.AppCompatTheme_viewInflaterClass, 255, 110, 61}, new int[]{175, 138, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 12, 194, 168, 39, 245, 60, 97, R.styleable.AppCompatTheme_windowFixedHeightMajor}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, R.styleable.AppCompatTheme_windowActionModeOverlay, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 109, 39, 176, 21, ModuleDescriptor.MODULE_VERSION, 197, 251, 223, ModuleDescriptor.MODULE_VERSION, 21, 5, 172, 254, R.styleable.AppCompatTheme_windowMinWidthMajor, 12, 181, 184, 96, 50, 193}, new int[]{OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, R.styleable.AppCompatTheme_windowFixedHeightMinor, 17, 138, 110, 213, 141, 136, R.styleable.AppCompatTheme_windowFixedHeightMajor, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, 102, R.styleable.AppCompatTheme_windowFixedHeightMajor, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_tooltipFrameBackground, 44, 175, 184, 59, 25, 225, 98, 81, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, 105, R.styleable.AppCompatTheme_windowFixedWidthMajor, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, R.styleable.AppCompatTheme_windowFixedHeightMinor, 21, 1, 253, 57, 54, 101, 248, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, R.styleable.AppCompatTheme_windowActionBar, 22, 238, 133, 238, 231, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 188, 237, 87, 191, 106, 16, 147, R.styleable.AppCompatTheme_windowActionBarOverlay, 23, 37, 90, 170, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 131, 88, R.styleable.AppCompatTheme_windowFixedHeightMajor, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, R.styleable.AppCompatTheme_windowActionBar, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 29, 232, 144, 238, 22, 150, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, R.styleable.AppCompatTheme_windowActionBar, 62, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 164, 13, 137, 245, 127, 67, 247, 28, ModuleDescriptor.MODULE_VERSION, 43, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 39, R.styleable.AppCompatTheme_windowActionBarOverlay, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, 188, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, 189, 143, 108, 196, 37, 185, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 134, 230, 245, 63, 197, 190, 250, 106, 185, 221, 175, 64, R.styleable.AppCompatTheme_tooltipForegroundColor, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, R.styleable.AppCompatTheme_windowMinWidthMajor, 86, 47, 11, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, R.styleable.AppCompatTheme_windowFixedWidthMajor, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, 167, 179, 25, 220, 232, 96, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f42870c = new int[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f42871d = new int[255];

    static {
        int i11 = 1;
        for (int i12 = 0; i12 < 255; i12++) {
            f42871d[i12] = i11;
            f42870c[i11] = i12;
            i11 <<= 1;
            if (i11 >= 256) {
                i11 ^= 301;
            }
        }
    }

    private static String a(CharSequence charSequence, int i11) {
        return b(charSequence, 0, charSequence.length(), i11);
    }

    private static String b(CharSequence charSequence, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = 0;
        while (true) {
            int[] iArr = f42868a;
            if (i16 >= iArr.length) {
                i16 = -1;
                break;
            }
            if (iArr[i16] == i13) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i13);
        }
        int[] iArr2 = f42869b[i16];
        char[] cArr = new char[i13];
        for (int i17 = 0; i17 < i13; i17++) {
            cArr[i17] = 0;
        }
        for (int i18 = i11; i18 < i11 + i12; i18++) {
            int i19 = i13 - 1;
            int iCharAt = cArr[i19] ^ charSequence.charAt(i18);
            while (i19 > 0) {
                if (iCharAt == 0 || (i15 = iArr2[i19]) == 0) {
                    cArr[i19] = cArr[i19 - 1];
                } else {
                    char c11 = cArr[i19 - 1];
                    int[] iArr3 = f42871d;
                    int[] iArr4 = f42870c;
                    cArr[i19] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i15]) % 255] ^ c11);
                }
                i19--;
            }
            if (iCharAt == 0 || (i14 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f42871d;
                int[] iArr6 = f42870c;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i14]) % 255];
            }
        }
        char[] cArr2 = new char[i13];
        for (int i21 = 0; i21 < i13; i21++) {
            cArr2[i21] = cArr[(i13 - i21) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String c(String str, k kVar) {
        if (str.length() != kVar.a()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb2 = new StringBuilder(kVar.a() + kVar.c());
        sb2.append(str);
        int iF = kVar.f();
        if (iF == 1) {
            sb2.append(a(str, kVar.c()));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr = new int[iF];
            int[] iArr2 = new int[iF];
            int[] iArr3 = new int[iF];
            int i11 = 0;
            while (i11 < iF) {
                int i12 = i11 + 1;
                iArr[i11] = kVar.b(i12);
                iArr2[i11] = kVar.d(i12);
                iArr3[i11] = 0;
                if (i11 > 0) {
                    iArr3[i11] = iArr3[i11 - 1] + iArr[i11];
                }
                i11 = i12;
            }
            for (int i13 = 0; i13 < iF; i13++) {
                StringBuilder sb3 = new StringBuilder(iArr[i13]);
                for (int i14 = i13; i14 < kVar.a(); i14 += iF) {
                    sb3.append(str.charAt(i14));
                }
                String strA = a(sb3.toString(), iArr2[i13]);
                int i15 = i13;
                int i16 = 0;
                while (i15 < iArr2[i13] * iF) {
                    sb2.setCharAt(kVar.a() + i15, strA.charAt(i16));
                    i15 += iF;
                    i16++;
                }
            }
        }
        return sb2.toString();
    }
}
