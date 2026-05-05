package com.adyen.threeds2.internal.ui.activity;

import android.animation.AnimatorSet;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b0;
import androidx.fragment.app.u;
import atd.au.AuthenticationRequestParameters;
import atd.aw.AuthenticationRequestParameters;
import atd.bb.ChallengeResultError;
import atd.c.ChallengeResultCompleted;
import atd.c.getAdditionalDetails;
import atd.c.onCompletion;
import atd.e.ChallengeResult;
import atd.n.getMessageVersion;
import atd.n.getSDKReferenceNumber;
import atd.p.getSDKEphemeralPublicKey;
import atd.y.protocolError;
import atd.z.getErrorDetails;
import com.adyen.threeds2.R;
import e7.d;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
final class getSDKAppID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static boolean AuthenticationRequestParameters;
    private static int BuildConfig;
    private static char[] ChallengeResultCancelled;
    private static int getMessageVersion;
    private static int getSDKEphemeralPublicKey;
    private static int getTransactionStatus;
    private getDeviceData ChallengeResult;
    final atd.ax.getSDKAppID getDeviceData;
    private final atd.ap.getDeviceData getSDKAppID;
    private final u getSDKReferenceNumber;
    final Queue<AnimatorSet> getSDKTransactionID = new ArrayDeque();

    /* JADX INFO: renamed from: com.adyen.threeds2.internal.ui.activity.getSDKAppID$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] AuthenticationRequestParameters;
        private static int getDeviceData = 1;
        private static int getSDKReferenceNumber;

        static {
            int[] iArr = new int[atd.h.getSDKTransactionID.values().length];
            AuthenticationRequestParameters = iArr;
            try {
                iArr[atd.h.getSDKTransactionID.SINGLE_TEXT_INPUT.ordinal()] = 1;
                int i11 = getDeviceData;
                int i12 = i11 ^ 5;
                int i13 = ((i11 & 5) | i12) << 1;
                int i14 = -i12;
                getSDKReferenceNumber = (((i13 | i14) << 1) - (i13 ^ i14)) % 128;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AuthenticationRequestParameters[atd.h.getSDKTransactionID.SINGLE_SELECT.ordinal()] = 2;
                int i15 = getDeviceData;
                getSDKReferenceNumber = ((((i15 | R.styleable.AppCompatTheme_windowMinWidthMajor) << 1) - (i15 ^ R.styleable.AppCompatTheme_windowMinWidthMajor)) - 1) % 128;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                AuthenticationRequestParameters[atd.h.getSDKTransactionID.MULTI_SELECT.ordinal()] = 3;
                int i16 = getSDKReferenceNumber;
                getDeviceData = ((i16 ^ 39) + ((i16 & 39) << 1)) % 128;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                AuthenticationRequestParameters[atd.h.getSDKTransactionID.OUT_OF_BAND.ordinal()] = 4;
                getSDKReferenceNumber = (getDeviceData + R.styleable.AppCompatTheme_windowActionModeOverlay) % 128;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                AuthenticationRequestParameters[atd.h.getSDKTransactionID.HTML_UI.ordinal()] = 5;
                int i17 = getDeviceData;
                getSDKReferenceNumber = ((((i17 | 68) << 1) - (i17 ^ 68)) - 1) % 128;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(int r5, short r6, byte r7) {
        /*
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r6 = r6 + 107
            byte[] r0 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.$$a
            int r7 = r7 * 3
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r5]
        L26:
            int r5 = r5 + 1
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.ui.activity.getSDKAppID.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        getTransactionStatus = 1;
        getMessageVersion = 0;
        BuildConfig = 1;
        ChallengeResult();
        int i11 = getSDKEphemeralPublicKey + R.styleable.AppCompatTheme_windowActionBar;
        getTransactionStatus = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 44 / 0;
        }
    }

    getSDKAppID(u uVar, atd.ax.getSDKAppID getsdkappid, atd.ap.getDeviceData getdevicedata) {
        this.getSDKReferenceNumber = uVar;
        this.getDeviceData = getsdkappid;
        this.getSDKAppID = getdevicedata;
    }

    public static /* synthetic */ Object AuthenticationRequestParameters(int i11, int i12, int i13, int i14, int i15, int i16, Object[] objArr) {
        int i17 = ~i11;
        int i18 = ~(i17 | i14);
        int i19 = ~i13;
        int i21 = ~(i19 | i14);
        int i22 = i18 | i21;
        int i23 = ~i14;
        int i24 = ~(i23 | i11);
        int i25 = (~(i13 | i17)) | i24 | i21;
        int i26 = (~(i19 | i11)) | (~(i23 | i19)) | i24;
        int i27 = i14 + i11 + i15 + ((-954185507) * i16) + (2055044340 * i12);
        int i28 = i27 * i27;
        int i29 = ((1110557339 * i14) - 760807424) + ((-878567756) * i11) + ((-1537228134) * i22) + (i25 * 768614067) + (768614067 * i26) + ((-1647181824) * i15) + (1313472512 * i16) + (606601216 * i12) + ((-1232666624) * i28);
        int i31 = (i14 * 1290134917) + 267690129 + (i11 * 1290136780) + (i22 * (-1242)) + (i25 * 621) + (i26 * 621) + (i15 * 1290136159) + (i16 * 826674179) + (i12 * 1594648204) + (i28 * 572063744);
        int i32 = i29 + (i31 * i31 * 607715328);
        if (i32 == 1) {
            return getSDKAppID(objArr);
        }
        if (i32 != 2) {
            return getDeviceData(objArr);
        }
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        getMessageVersion = (BuildConfig + 31) % 128;
        View viewChallengeResultCancelled = getsdkappid.ChallengeResultCancelled();
        if (!(viewChallengeResultCancelled instanceof atd.au.getDeviceData)) {
            return null;
        }
        getMessageVersion = (BuildConfig + 27) % 128;
        return (atd.au.getDeviceData) viewChallengeResultCancelled;
    }

    private View BuildConfig() {
        int i11;
        int i12 = getMessageVersion + 63;
        BuildConfig = i12 % 128;
        if (i12 % 2 == 0) {
            getSDKEphemeralPublicKey().getChildCount();
            throw null;
        }
        ViewGroup sDKEphemeralPublicKey = getSDKEphemeralPublicKey();
        int childCount = sDKEphemeralPublicKey.getChildCount();
        if (childCount > 0) {
            i11 = childCount - 1;
            getMessageVersion = (BuildConfig + 105) % 128;
        } else {
            i11 = 0;
        }
        return sDKEphemeralPublicKey.getChildAt(i11);
    }

    static void ChallengeResult() {
        ChallengeResultCancelled = new char[]{63416, 63484, 63483, 63459, 63459, 63458, 63464, 63459, 63456, 63482, 63481, 63458, 63457, 63462, 63466, 63460};
    }

    private View ChallengeResultCancelled() {
        BuildConfig = (getMessageVersion + 33) % 128;
        View childAt = getSDKEphemeralPublicKey().getChildAt(0);
        int i11 = getMessageVersion + 67;
        BuildConfig = i11 % 128;
        if (i11 % 2 != 0) {
            return childAt;
        }
        throw null;
    }

    private static void a(int[] iArr, String str, boolean z11, Object[] objArr) throws Throwable {
        int i11;
        int i12;
        char[] cArr;
        char[] cArr2;
        char c11;
        byte[] bArr;
        int i13;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        ChallengeResultError challengeResultError = new ChallengeResultError();
        int i14 = iArr[0];
        int i15 = 1;
        int i16 = iArr[1];
        int i17 = iArr[2];
        int i18 = iArr[3];
        char[] cArr3 = ChallengeResultCancelled;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            i11 = 2;
            int i19 = 0;
            while (i19 < length) {
                try {
                    int i21 = i15;
                    Object[] objArr2 = {Integer.valueOf(cArr3[i19])};
                    Object sDKTransactionID = ChallengeResult.getSDKTransactionID(754517312);
                    if (sDKTransactionID == null) {
                        bArr = bArr2;
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        i13 = i19;
                        sDKTransactionID = ChallengeResult.getDeviceData((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2943, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 36 - Process.getGidForName(""), -258931888, false, $$c(b11, b12, b12), new Class[]{cls});
                    } else {
                        bArr = bArr2;
                        i13 = i19;
                    }
                    cArr4[i13] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i19 = i13 + 1;
                    i15 = i21;
                    bArr2 = bArr;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        } else {
            i11 = 2;
        }
        byte[] bArr3 = bArr2;
        int i22 = i15;
        char[] cArr5 = new char[i16];
        System.arraycopy(cArr3, i14, cArr5, 0, i16);
        if (bArr3 != null) {
            int i23 = $11 + 63;
            $10 = i23 % 128;
            if (i23 % 2 != 0) {
                cArr2 = new char[i16];
                challengeResultError.AuthenticationRequestParameters = i22;
                c11 = 1;
            } else {
                cArr2 = new char[i16];
                challengeResultError.AuthenticationRequestParameters = 0;
                c11 = 0;
            }
            while (true) {
                int i24 = challengeResultError.AuthenticationRequestParameters;
                if (i24 >= i16) {
                    break;
                }
                int i25 = $10;
                $11 = (i25 + 81) % 128;
                if (bArr3[i24] == 1) {
                    int i26 = i25 + 99;
                    $11 = i26 % 128;
                    if (i26 % 2 == 0) {
                        char c12 = cArr5[i24];
                        Object[] objArr3 = new Object[i11];
                        objArr3[1] = Integer.valueOf(c11);
                        objArr3[0] = Integer.valueOf(c12);
                        Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(788825057);
                        if (sDKTransactionID2 == null) {
                            byte b13 = (byte) 0;
                            byte b14 = (byte) (b13 + 1);
                            sDKTransactionID2 = ChallengeResult.getDeviceData(3095 - ExpandableListView.getPackedPositionType(0L), (char) (14367 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 18 - TextUtils.indexOf("", "", 0), -210991631, false, $$c(b13, b14, (byte) (b14 - 1)), new Class[]{cls, cls});
                        }
                        cArr2[i24] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        int i27 = 82 / 0;
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr5[i24]), Integer.valueOf(c11)};
                        Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(788825057);
                        if (sDKTransactionID3 == null) {
                            byte b15 = (byte) 0;
                            byte b16 = (byte) (b15 + 1);
                            sDKTransactionID3 = ChallengeResult.getDeviceData(3095 - View.resolveSize(0, 0), (char) (14367 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 17 - TextUtils.lastIndexOf("", '0', 0, 0), -210991631, false, $$c(b15, b16, (byte) (b16 - 1)), new Class[]{cls, cls});
                        }
                        cArr2[i24] = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(cArr5[i24]), Integer.valueOf(c11)};
                    Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(-565071239);
                    if (sDKTransactionID4 == null) {
                        byte b17 = (byte) 0;
                        byte b18 = (byte) (b17 + 3);
                        sDKTransactionID4 = ChallengeResult.getDeviceData(2773 - Process.getGidForName(""), (char) (13108 - AndroidCharacter.getMirror('0')), MotionEvent.axisFromString("") + 26, 37336169, false, $$c(b17, b18, (byte) (b18 - 3)), new Class[]{cls, cls});
                    }
                    cArr2[i24] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                }
                c11 = cArr2[challengeResultError.AuthenticationRequestParameters];
                Object[] objArr6 = {challengeResultError, challengeResultError};
                Object sDKTransactionID5 = ChallengeResult.getSDKTransactionID(2107237619);
                if (sDKTransactionID5 == null) {
                    sDKTransactionID5 = ChallengeResult.getDeviceData(2278 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (65522 - View.MeasureSpec.getSize(0)), 33 - TextUtils.lastIndexOf("", '0', 0), -1577983261, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID5).invoke(null, objArr6);
                i11 = 2;
            }
            $11 = ($10 + 39) % 128;
            cArr5 = cArr2;
        }
        if (i18 > 0) {
            char[] cArr6 = new char[i16];
            System.arraycopy(cArr5, 0, cArr6, 0, i16);
            int i28 = i16 - i18;
            System.arraycopy(cArr6, 0, cArr5, i28, i18);
            System.arraycopy(cArr6, i18, cArr5, 0, i28);
        }
        if (z11) {
            int i29 = $11 + 7;
            $10 = i29 % 128;
            if (i29 % 2 != 0) {
                cArr = new char[i16];
                i12 = 0;
            } else {
                i12 = 0;
                cArr = new char[i16];
            }
            challengeResultError.AuthenticationRequestParameters = i12;
            while (true) {
                int i31 = challengeResultError.AuthenticationRequestParameters;
                if (i31 >= i16) {
                    break;
                }
                cArr[i31] = cArr5[(i16 - i31) - 1];
                challengeResultError.AuthenticationRequestParameters = i31 + 1;
            }
            $10 = ($11 + 21) % 128;
            cArr5 = cArr;
        }
        if (i17 > 0) {
            challengeResultError.AuthenticationRequestParameters = 0;
            while (true) {
                int i32 = challengeResultError.AuthenticationRequestParameters;
                if (i32 >= i16) {
                    break;
                }
                cArr5[i32] = (char) (cArr5[i32] - iArr[2]);
                challengeResultError.AuthenticationRequestParameters = i32 + 1;
            }
        }
        String str3 = new String(cArr5);
        $10 = ($11 + 13) % 128;
        objArr[0] = str3;
    }

    static boolean getSDKAppID() {
        int i11 = (getMessageVersion + 5) % 128;
        BuildConfig = i11;
        boolean z11 = AuthenticationRequestParameters;
        getMessageVersion = (i11 + 69) % 128;
        return z11;
    }

    private ViewGroup getSDKEphemeralPublicKey() {
        int i11 = BuildConfig + 109;
        getMessageVersion = i11 % 128;
        if (i11 % 2 == 0) {
            return (ViewGroup) this.getSDKReferenceNumber.findViewById(android.R.id.content);
        }
        int i12 = 46 / 0;
        return (ViewGroup) this.getSDKReferenceNumber.findViewById(android.R.id.content);
    }

    private void getSDKTransactionID(View view) {
        View viewBuildConfig = BuildConfig();
        if (viewBuildConfig == null) {
            this.getSDKReferenceNumber.setContentView(view);
        } else if (!viewBuildConfig.equals(view)) {
            int i11 = getMessageVersion + 67;
            BuildConfig = i11 % 128;
            if (i11 % 2 == 0) {
                getSDKTransactionID(viewBuildConfig, view);
                throw null;
            }
            getSDKTransactionID(viewBuildConfig, view);
            BuildConfig = (getMessageVersion + 67) % 128;
        }
        AuthenticationRequestParameters(view);
        BuildConfig = (getMessageVersion + 25) % 128;
    }

    static void init$0() {
        $$a = new byte[]{121, 73, 61, -82};
        $$b = R.styleable.AppCompatTheme_windowMinWidthMinor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005d, code lost:
    
        if (r0 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005f, code lost:
    
        r8.ChallengeResult = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        r0 = com.adyen.threeds2.internal.ui.activity.getDeviceData.getSDKReferenceNumber();
        r8.ChallengeResult = r0;
        r6 = r8.getSDKReferenceNumber.getSupportFragmentManager();
        r3 = new java.lang.Object[1];
        a(new int[]{0, 16, 35, 1}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000", true, r3);
        r0.show(r6, ((java.lang.String) r3[0]).intern());
        com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig = (com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion + com.adyen.threeds2.R.styleable.AppCompatTheme_windowFixedWidthMinor) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003a, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void getDeviceData() throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = getSDKAppID()
            if (r0 != 0) goto L8a
            int r0 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig
            int r0 = r0 + 75
            int r1 = r0 % 128
            com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion = r1
            int r0 = r0 % 2
            java.lang.String r1 = "\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            r2 = 35
            r3 = 16
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L3d
            AuthenticationRequestParameters(r4)
            androidx.fragment.app.u r0 = r8.getSDKReferenceNumber
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            int[] r6 = new int[]{r4, r3, r2, r5}
            java.lang.Object[] r7 = new java.lang.Object[r5]
            a(r6, r1, r4, r7)
            r6 = r7[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            androidx.fragment.app.Fragment r0 = r0.findFragmentByTag(r6)
            com.adyen.threeds2.internal.ui.activity.getDeviceData r0 = (com.adyen.threeds2.internal.ui.activity.getDeviceData) r0
            if (r0 == 0) goto L62
            goto L5f
        L3d:
            AuthenticationRequestParameters(r5)
            androidx.fragment.app.u r0 = r8.getSDKReferenceNumber
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            int[] r6 = new int[]{r4, r3, r2, r5}
            java.lang.Object[] r7 = new java.lang.Object[r5]
            a(r6, r1, r5, r7)
            r6 = r7[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            androidx.fragment.app.Fragment r0 = r0.findFragmentByTag(r6)
            com.adyen.threeds2.internal.ui.activity.getDeviceData r0 = (com.adyen.threeds2.internal.ui.activity.getDeviceData) r0
            if (r0 == 0) goto L62
        L5f:
            r8.ChallengeResult = r0
            return
        L62:
            com.adyen.threeds2.internal.ui.activity.getDeviceData r0 = com.adyen.threeds2.internal.ui.activity.getDeviceData.getSDKReferenceNumber()
            r8.ChallengeResult = r0
            androidx.fragment.app.u r6 = r8.getSDKReferenceNumber
            androidx.fragment.app.FragmentManager r6 = r6.getSupportFragmentManager()
            int[] r2 = new int[]{r4, r3, r2, r5}
            java.lang.Object[] r3 = new java.lang.Object[r5]
            a(r2, r1, r5, r3)
            r1 = r3[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.show(r6, r1)
            int r0 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion
            int r0 = r0 + 123
            int r0 = r0 % 128
            com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig = r0
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.ui.activity.getSDKAppID.getDeviceData():void");
    }

    final void getMessageVersion() {
        this.getSDKTransactionID.poll();
        if (!this.getSDKTransactionID.isEmpty()) {
            int i11 = BuildConfig + 101;
            getMessageVersion = i11 % 128;
            if (i11 % 2 != 0) {
                this.getSDKTransactionID.peek();
                throw null;
            }
            AnimatorSet animatorSetPeek = this.getSDKTransactionID.peek();
            if (animatorSetPeek != null) {
                animatorSetPeek.start();
            }
        }
        int i12 = getMessageVersion + 11;
        BuildConfig = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    final void getSDKReferenceNumber() {
        while (!this.getSDKTransactionID.isEmpty()) {
            AnimatorSet animatorSetPoll = this.getSDKTransactionID.poll();
            if (animatorSetPoll != null) {
                int i11 = getMessageVersion + 41;
                BuildConfig = i11 % 128;
                if (i11 % 2 == 0) {
                    animatorSetPoll.cancel();
                    animatorSetPoll.removeAllListeners();
                    throw null;
                }
                animatorSetPoll.cancel();
                animatorSetPoll.removeAllListeners();
                BuildConfig = (getMessageVersion + R.styleable.AppCompatTheme_windowFixedWidthMinor) % 128;
            }
        }
    }

    final void getSDKAppID(atd.c.getSDKTransactionID getsdktransactionid) throws Throwable {
        int sDKAppID = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID2 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID3 = getMessageVersion.getDeviceData.getSDKAppID();
        atd.au.getDeviceData getdevicedata = (atd.au.getDeviceData) AuthenticationRequestParameters(1532928193, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID, -1532928191, sDKAppID2, sDKAppID3, new Object[]{this});
        if (getdevicedata != null) {
            int i11 = getMessageVersion + 63;
            BuildConfig = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            if (getdevicedata instanceof AuthenticationRequestParameters) {
                return;
            }
            int i12 = AnonymousClass5.AuthenticationRequestParameters[getsdktransactionid.getSDKTransactionID().ordinal()];
            if (i12 != 4) {
                if (i12 != 5) {
                    return;
                }
                ((atd.au.getSDKTransactionID) getdevicedata).getSDKReferenceNumber((atd.c.ChallengeResult) getsdktransactionid);
            } else {
                int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
                int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
                int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
                atd.au.getSDKAppID.AuthenticationRequestParameters(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, sDKReferenceNumber, new Object[]{(atd.au.getSDKAppID) getdevicedata, (ChallengeResultCompleted) getsdktransactionid}, sDKReferenceNumber2, -244795152, 244795158);
                BuildConfig = (getMessageVersion + 27) % 128;
            }
        }
    }

    private static void AuthenticationRequestParameters(boolean z11) {
        int i11 = (BuildConfig + R.styleable.AppCompatTheme_windowFixedHeightMinor) % 128;
        getMessageVersion = i11;
        AuthenticationRequestParameters = z11;
        BuildConfig = (i11 + 31) % 128;
    }

    private void AuthenticationRequestParameters(@NonNull View view) {
        final View viewFindViewById = view.findViewById(R.id.layout_toolbar);
        AuthenticationRequestParameters.C0132AuthenticationRequestParameters c0132AuthenticationRequestParameters = atd.aw.AuthenticationRequestParameters.AuthenticationRequestParameters;
        final atd.aw.AuthenticationRequestParameters sDKTransactionID = AuthenticationRequestParameters.C0132AuthenticationRequestParameters.getSDKTransactionID(viewFindViewById);
        final View viewFindViewById2 = view.findViewById(R.id.scrollView_content);
        final atd.aw.AuthenticationRequestParameters sDKTransactionID2 = AuthenticationRequestParameters.C0132AuthenticationRequestParameters.getSDKTransactionID(viewFindViewById2);
        ViewCompat.u0(view, new b0() { // from class: com.adyen.threeds2.internal.ui.activity.getSDKAppID.2
            private static int ChallengeResult = 0;
            private static int ChallengeResultCancelled = 1;

            @Override // androidx.core.view.b0
            @NonNull
            public final WindowInsetsCompat onApplyWindowInsets(@NonNull View view2, @NonNull WindowInsetsCompat windowInsetsCompat) {
                int i11 = ChallengeResult;
                int i12 = (i11 & 83) + (i11 | 83);
                ChallengeResultCancelled = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = WindowInsetsCompat.p.i();
                    int iC = WindowInsetsCompat.p.c();
                    int i14 = ((~iC) & i13) | ((~i13) & iC);
                    int i15 = i13 & iC;
                    int i16 = (i15 & i14) | (i14 ^ i15);
                    int iD = WindowInsetsCompat.p.d();
                    int i17 = i16 ^ iD;
                    int i18 = i16 & iD;
                    windowInsetsCompat.f((i18 & i17) | (i17 ^ i18));
                    throw null;
                }
                int i19 = WindowInsetsCompat.p.i();
                int iC2 = WindowInsetsCompat.p.c();
                d dVarF = windowInsetsCompat.f((i19 & iC2) | (i19 ^ iC2) | WindowInsetsCompat.p.d());
                View view3 = viewFindViewById;
                if (view3 != null) {
                    int sDKReferenceNumber = sDKTransactionID.getSDKReferenceNumber();
                    int i21 = -(-dVarF.f25006a);
                    int i22 = sDKReferenceNumber ^ i21;
                    int i23 = (sDKReferenceNumber & i21) << 1;
                    int i24 = ((i22 | i23) << 1) - (i23 ^ i22);
                    int deviceData = sDKTransactionID.getDeviceData();
                    int i25 = -(-dVarF.f25007b);
                    int i26 = deviceData & i25;
                    int i27 = i26 + ((deviceData ^ i25) | i26);
                    int sDKTransactionID3 = sDKTransactionID.getSDKTransactionID();
                    int i28 = dVarF.f25008c;
                    int iAuthenticationRequestParameters = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int i29 = i28 * 370;
                    int i31 = sDKTransactionID3 * 370;
                    int i32 = ((i29 | i31) << 1) - (i29 ^ i31);
                    int i33 = ~sDKTransactionID3;
                    int i34 = ~i28;
                    int i35 = (i28 & i33) | (sDKTransactionID3 & i34);
                    int i36 = i28 & sDKTransactionID3;
                    int i37 = (i35 & i36) | (i35 ^ i36);
                    int i38 = ~iAuthenticationRequestParameters;
                    int i39 = i37 & i38;
                    int i41 = (((i37 | i38) & (~i39)) | i39) * (-369);
                    int i42 = (i32 ^ i41) + ((i41 & i32) << 1);
                    int i43 = (~i28) & (i34 | i28);
                    int i44 = ~iAuthenticationRequestParameters;
                    int i45 = (i44 | iAuthenticationRequestParameters) & i38;
                    int i46 = ~((i43 & i45) | (i43 ^ i45));
                    int i47 = ((~i46) & sDKTransactionID3) | (i46 & i33);
                    int i48 = i46 & sDKTransactionID3;
                    int i49 = ((i48 & i47) | (i47 ^ i48)) * (-369);
                    int i51 = i42 & i49;
                    int i52 = -(-((i49 ^ i42) | i51));
                    int i53 = (i51 ^ i52) + ((i52 & i51) << 1);
                    int i54 = ~sDKTransactionID3;
                    int i55 = i54 & i28;
                    int i56 = (i54 | i28) & (~i55);
                    int i57 = ~((i56 & i55) | (i56 ^ i55));
                    int i58 = ~((iAuthenticationRequestParameters & i28) | (i28 ^ iAuthenticationRequestParameters));
                    int i59 = (i58 & i57) | ((~i58) & i57) | ((~i57) & i58);
                    int i61 = ~i28;
                    int i62 = (i61 & i44) | (i61 ^ i44);
                    int i63 = (i33 & i62) | ((~i62) & sDKTransactionID3);
                    int i64 = sDKTransactionID3 & i62;
                    int i65 = ~((i64 & i63) | (i63 ^ i64));
                    int i66 = i59 & i65;
                    int i67 = (i65 | i59) & (~i66);
                    int i68 = ((i67 & i66) | (i67 ^ i66)) * 369;
                    view3.setPadding(i24, i27, ((i53 | i68) << 1) - (i68 ^ i53), sDKTransactionID.getSDKAppID());
                    int i69 = ChallengeResult;
                    int i71 = i69 & 101;
                    int i72 = -(-((i69 ^ 101) | i71));
                    ChallengeResultCancelled = ((i71 ^ i72) + ((i72 & i71) << 1)) % 128;
                }
                View view4 = viewFindViewById2;
                if (view4 != null) {
                    ChallengeResultCancelled = (ChallengeResult + 45) % 128;
                    int sDKReferenceNumber2 = sDKTransactionID2.getSDKReferenceNumber();
                    int i73 = dVarF.f25006a;
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i74 = i73 * 860;
                    int i75 = -(~(-(-(sDKReferenceNumber2 * (-858)))));
                    int i76 = ((i74 & i75) + (i74 | i75)) - 1;
                    int i77 = ~iIdentityHashCode;
                    int i78 = (i73 & i77) | ((~i73) & iIdentityHashCode);
                    int i79 = i73 & iIdentityHashCode;
                    int i81 = (i76 - (~(-(~(((i78 & i79) | (i78 ^ i79)) * (-859)))))) - 2;
                    int i82 = ~iIdentityHashCode;
                    int i83 = i82 & i73;
                    int i84 = (i82 | i73) & (~i83);
                    int i85 = ~((i84 & i83) | (i84 ^ i83));
                    int i86 = ~i73;
                    int i87 = ~sDKReferenceNumber2;
                    int i88 = i86 ^ i87;
                    int i89 = i86 & i87;
                    int i91 = (i89 & i88) | (i88 ^ i89);
                    int i92 = i91 ^ iIdentityHashCode;
                    int i93 = iIdentityHashCode & i91;
                    int i94 = (i93 & i92) | (i92 ^ i93);
                    int i95 = (i94 | (~i94)) & (~i94);
                    int i96 = i85 & i95;
                    int i97 = (i95 | i85) & (~i96);
                    int i98 = -(-(((i97 & i96) | (i97 ^ i96)) * 859));
                    int i99 = i81 & i98;
                    int i100 = ((i81 ^ i98) | i99) << 1;
                    int i101 = -((i98 | i81) & (~i99));
                    int i102 = (i100 & i101) + (i101 | i100);
                    int i103 = i87 & i77;
                    int i104 = ~(i103 | ((i77 | i87) & (~i103)));
                    int i105 = i87 ^ i73;
                    int i106 = i87 & i73;
                    int i107 = (i106 & i105) | (i105 ^ i106);
                    int i108 = (i107 | (~i107)) & (~i107);
                    int i109 = -(-(((i108 & i104) | (i104 ^ i108)) * 859));
                    int i110 = (((i102 ^ i109) | (i102 & i109)) << 1) - ((i109 & (~i102)) | ((~i109) & i102));
                    int deviceData2 = sDKTransactionID2.getDeviceData();
                    int sDKTransactionID4 = sDKTransactionID2.getSDKTransactionID();
                    int i111 = dVarF.f25008c;
                    int iAuthenticationRequestParameters2 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int i112 = i111 * 193;
                    int i113 = -(-(sDKTransactionID4 * 193));
                    int i114 = (i112 & i113) + (i112 | i113);
                    int i115 = ~iAuthenticationRequestParameters2;
                    int i116 = ~i111;
                    int i117 = ~sDKTransactionID4;
                    int i118 = (i116 & i117) | ((~i116) & sDKTransactionID4);
                    int i119 = i116 & sDKTransactionID4;
                    int i120 = ~((i118 & i119) | (i118 ^ i119));
                    int i121 = i115 ^ i120;
                    int i122 = i120 & i115;
                    int i123 = ((i122 & i121) | (i121 ^ i122)) * (-192);
                    int i124 = i114 & i123;
                    int i125 = (i114 | i123) & (~i124);
                    int i126 = i124 << 1;
                    int i127 = ((i125 | i126) << 1) - (i125 ^ i126);
                    int i128 = i116 & i117;
                    int i129 = (i116 | i117) & (~i128);
                    int i130 = ~((i129 & i128) | (i129 ^ i128));
                    int i131 = ~sDKTransactionID4;
                    int i132 = ~iAuthenticationRequestParameters2;
                    int i133 = i131 & i132;
                    int i134 = ~(((~i133) & (i131 | i132)) | i133);
                    int i135 = (i134 & (~i130)) | ((~i134) & i130);
                    int i136 = i130 & i134;
                    int i137 = -(-(((i135 & i136) | (i135 ^ i136)) * (-384)));
                    int i138 = i127 & i137;
                    int i139 = ((i137 | i127) & (~i138)) + (i138 << 1);
                    int i140 = ~i111;
                    int i141 = ~i111;
                    int i142 = i140 & (i141 | i111);
                    int i143 = (i142 & i131) | (i142 ^ i131);
                    int i144 = ((~i143) & iAuthenticationRequestParameters2) | (i143 & i132);
                    int i145 = i143 & iAuthenticationRequestParameters2;
                    int i146 = ~((i144 & i145) | (i144 ^ i145));
                    int i147 = i115 & (i132 | iAuthenticationRequestParameters2);
                    int i148 = i131 ^ i147;
                    int i149 = i147 & i131;
                    int i150 = (i149 & i148) | (i148 ^ i149);
                    int i151 = i150 & i111;
                    int i152 = (i150 | i111) & (~i151);
                    int i153 = ~((i152 & i151) | (i152 ^ i151));
                    int i154 = i146 ^ i153;
                    int i155 = i146 & i153;
                    int i156 = (i155 & i154) | (i154 ^ i155);
                    int i157 = (i111 & sDKTransactionID4) | (i111 & i117) | (sDKTransactionID4 & i141);
                    int i158 = (i157 & i132) | ((~i157) & iAuthenticationRequestParameters2);
                    int i159 = i157 & iAuthenticationRequestParameters2;
                    int i160 = ~((i159 & i158) | (i158 ^ i159));
                    int i161 = ((~i160) & i156) | ((~i156) & i160);
                    int i162 = i156 & i160;
                    int i163 = -(~(((i162 & i161) | (i161 ^ i162)) * 192));
                    int i164 = (((i139 | i163) << 1) - (i139 ^ i163)) - 1;
                    int sDKAppID = sDKTransactionID2.getSDKAppID();
                    int i165 = dVarF.f25009d;
                    int i166 = ((sDKAppID ^ i165) | (sDKAppID & i165)) << 1;
                    int i167 = -((i165 & (~sDKAppID)) | ((~i165) & sDKAppID));
                    view4.setPadding(i110, deviceData2, i164, ((i166 | i167) << 1) - (i167 ^ i166));
                    ChallengeResultCancelled = (ChallengeResult + 25) % 128;
                }
                int i168 = ChallengeResultCancelled;
                int i169 = (i168 & (-108)) | ((~i168) & 107);
                int i170 = -(-((i168 & 107) << 1));
                ChallengeResult = ((i169 & i170) + (i170 | i169)) % 128;
                return windowInsetsCompat;
            }
        });
        view.requestApplyInsets();
        int i11 = getMessageVersion + 3;
        BuildConfig = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void getSDKTransactionID(final android.view.View r8, final android.view.View r9) {
        /*
            r7 = this;
            int r0 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion
            int r0 = r0 + 121
            int r1 = r0 % 128
            com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            if (r0 == 0) goto L80
            int r0 = com.adyen.threeds2.R.id.scrollView_content
            android.view.View r3 = r8.findViewById(r0)
            android.view.View r0 = r9.findViewById(r0)
            if (r0 == 0) goto L1d
            r4 = 0
            r0.setAlpha(r4)
        L1d:
            r7.getSDKAppID(r9)
            if (r3 == 0) goto L2e
            android.util.Property r4 = android.view.View.ALPHA
            float[] r5 = new float[r1]
            r5 = {x008a: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r4, r5)
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r0 == 0) goto L3c
            android.util.Property r2 = android.view.View.ALPHA
            float[] r4 = new float[r1]
            r4 = {x0092: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r0, r2, r4)
        L3c:
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L59
            int r6 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion
            int r6 = r6 + 23
            int r6 = r6 % 128
            com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig = r6
            if (r2 == 0) goto L59
            android.animation.Animator[] r1 = new android.animation.Animator[r1]
            r1[r5] = r3
            r1[r4] = r2
            r0.playTogether(r1)
            goto L74
        L59:
            if (r2 == 0) goto L6b
            android.animation.Animator[] r1 = new android.animation.Animator[r4]
            r1[r5] = r2
            r0.playTogether(r1)
            int r1 = com.adyen.threeds2.internal.ui.activity.getSDKAppID.BuildConfig
            int r1 = r1 + 53
            int r1 = r1 % 128
            com.adyen.threeds2.internal.ui.activity.getSDKAppID.getMessageVersion = r1
            goto L74
        L6b:
            if (r3 == 0) goto L74
            android.animation.Animator[] r1 = new android.animation.Animator[r4]
            r1[r5] = r3
            r0.playTogether(r1)
        L74:
            com.adyen.threeds2.internal.ui.activity.getSDKAppID$4 r1 = new com.adyen.threeds2.internal.ui.activity.getSDKAppID$4
            r1.<init>()
            r0.addListener(r1)
            r7.getSDKTransactionID(r0)
            return
        L80:
            int r0 = com.adyen.threeds2.R.id.scrollView_content
            r8.findViewById(r0)
            r9.findViewById(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.ui.activity.getSDKAppID.getSDKTransactionID(android.view.View, android.view.View):void");
    }

    final void getSDKReferenceNumber(View view) {
        int sDKAppID = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID2 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID3 = getMessageVersion.getDeviceData.getSDKAppID();
        AuthenticationRequestParameters(1563987288, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID, -1563987287, sDKAppID2, sDKAppID3, new Object[]{this, view});
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        View view = (View) objArr[1];
        int i11 = getMessageVersion + 5;
        BuildConfig = i11 % 128;
        if (i11 % 2 != 0) {
            getsdkappid.getSDKEphemeralPublicKey().removeView(view);
            getMessageVersion = (BuildConfig + 57) % 128;
            return null;
        }
        getsdkappid.getSDKEphemeralPublicKey().removeView(view);
        throw null;
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i11 = BuildConfig + 65;
        getMessageVersion = i11 % 128;
        if (i11 % 2 == 0) {
            if (getSDKAppID()) {
                getMessageVersion = (BuildConfig + 35) % 128;
                AuthenticationRequestParameters(false);
                getDeviceData getdevicedata = getsdkappid.ChallengeResult;
                if (getdevicedata != null && getdevicedata.isAdded()) {
                    int i12 = getMessageVersion + 41;
                    BuildConfig = i12 % 128;
                    if (i12 % 2 == 0) {
                        getsdkappid.ChallengeResult.dismiss();
                        getsdkappid.ChallengeResult = null;
                        int i13 = 78 / 0;
                    } else {
                        getsdkappid.ChallengeResult.dismiss();
                        getsdkappid.ChallengeResult = null;
                    }
                }
            }
            return null;
        }
        getSDKAppID();
        throw null;
    }

    final void AuthenticationRequestParameters() {
        int sDKAppID = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID2 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID3 = getMessageVersion.getDeviceData.getSDKAppID();
        AuthenticationRequestParameters(1359784443, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID, -1359784443, sDKAppID2, sDKAppID3, new Object[]{this});
    }

    private void getSDKAppID(View view) {
        ViewGroup sDKEphemeralPublicKey = getSDKEphemeralPublicKey();
        if (view instanceof atd.au.AuthenticationRequestParameters) {
            int i11 = getMessageVersion + R.styleable.AppCompatTheme_toolbarStyle;
            BuildConfig = i11 % 128;
            if (i11 % 2 != 0) {
                sDKEphemeralPublicKey.addView(view, sDKEphemeralPublicKey.getChildCount());
                int i12 = BuildConfig + 95;
                getMessageVersion = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 67 / 0;
                    return;
                }
                return;
            }
            sDKEphemeralPublicKey.addView(view, sDKEphemeralPublicKey.getChildCount());
            throw null;
        }
        sDKEphemeralPublicKey.addView(view, 0);
    }

    final void getDeviceData(atd.c.getSDKTransactionID getsdktransactionid) throws Throwable {
        BuildConfig = (getMessageVersion + 101) % 128;
        int sDKAppID = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID2 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID3 = getMessageVersion.getDeviceData.getSDKAppID();
        AuthenticationRequestParameters(1359784443, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID, -1359784443, sDKAppID2, sDKAppID3, new Object[]{this});
        int i11 = AnonymousClass5.AuthenticationRequestParameters[getsdktransactionid.getSDKTransactionID().ordinal()];
        if (i11 == 1) {
            View challengeResult = new atd.au.ChallengeResult(this.getSDKReferenceNumber);
            getSDKTransactionID(challengeResult);
            int iAuthenticationRequestParameters = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
            atd.au.ChallengeResult.getSDKTransactionID(-108279692, getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters(), getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters(), iAuthenticationRequestParameters, 108279695, getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters(), new Object[]{challengeResult, (onCompletion) getsdktransactionid});
        } else if (i11 == 2 || i11 == 3) {
            View getsdkephemeralpublickey = new atd.au.getSDKEphemeralPublicKey(this.getSDKReferenceNumber);
            getSDKTransactionID(getsdkephemeralpublickey);
            int deviceData = protocolError.getSDKTransactionID.getDeviceData();
            int deviceData2 = protocolError.getSDKTransactionID.getDeviceData();
            atd.au.getSDKEphemeralPublicKey.getSDKReferenceNumber(deviceData, protocolError.getSDKTransactionID.getDeviceData(), 1120330753, -1120330751, new Object[]{getsdkephemeralpublickey, (getAdditionalDetails) getsdktransactionid}, deviceData2, protocolError.getSDKTransactionID.getDeviceData());
        } else if (i11 == 4) {
            View getsdkappid = new atd.au.getSDKAppID(this.getSDKReferenceNumber);
            getSDKTransactionID(getsdkappid);
            int sDKReferenceNumber = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber2 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber3 = getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber();
            atd.au.getSDKAppID.AuthenticationRequestParameters(getSDKReferenceNumber.getSDKTransactionID.getSDKReferenceNumber(), sDKReferenceNumber3, sDKReferenceNumber, new Object[]{getsdkappid, (ChallengeResultCompleted) getsdktransactionid}, sDKReferenceNumber2, -577223693, 577223697);
        } else if (i11 == 5) {
            atd.au.getSDKTransactionID getsdktransactionid2 = new atd.au.getSDKTransactionID(this.getSDKReferenceNumber);
            getSDKTransactionID(getsdktransactionid2);
            getsdktransactionid2.getSDKAppID((atd.c.ChallengeResult) getsdktransactionid);
            getMessageVersion = (BuildConfig + 107) % 128;
        } else {
            throw atd.aa.getSDKReferenceNumber.CHALLENGE_PRESENTATION_FAILURE.getDeviceData();
        }
        int sDKAppID4 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID5 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID6 = getMessageVersion.getDeviceData.getSDKAppID();
        atd.au.getDeviceData getdevicedata = (atd.au.getDeviceData) AuthenticationRequestParameters(1532928193, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID4, -1532928191, sDKAppID5, sDKAppID6, new Object[]{this});
        if (getdevicedata != null) {
            getMessageVersion = (BuildConfig + R.styleable.AppCompatTheme_tooltipFrameBackground) % 128;
            getdevicedata.setOverlayDetectionListener(this.getSDKAppID);
            getMessageVersion = (BuildConfig + 99) % 128;
        }
    }

    private void getSDKTransactionID(AnimatorSet animatorSet) {
        if (this.getSDKTransactionID.isEmpty()) {
            getMessageVersion = (BuildConfig + 97) % 128;
            this.getSDKTransactionID.add(animatorSet);
            animatorSet.start();
            int i11 = getMessageVersion + R.styleable.AppCompatTheme_windowMinWidthMinor;
            BuildConfig = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            return;
        }
        this.getSDKTransactionID.add(animatorSet);
    }

    final atd.au.getDeviceData getSDKTransactionID() {
        int sDKAppID = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID2 = getMessageVersion.getDeviceData.getSDKAppID();
        int sDKAppID3 = getMessageVersion.getDeviceData.getSDKAppID();
        return (atd.au.getDeviceData) AuthenticationRequestParameters(1532928193, getMessageVersion.getDeviceData.getSDKAppID(), sDKAppID, -1532928191, sDKAppID2, sDKAppID3, new Object[]{this});
    }
}
