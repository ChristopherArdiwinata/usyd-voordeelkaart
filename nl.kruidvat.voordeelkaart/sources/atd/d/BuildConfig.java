package atd.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import atd.d.getTransactionStatus;
import atd.n.getSDKTransactionID;
import atd.y.timedout;
import atd.z.getErrorDetails;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig extends getDeviceData {
    private static int ChallengeResult = 1;
    private static final int getDeviceData;
    private static final int getSDKAppID;
    private static int getSDKEphemeralPublicKey = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;
    private final Executor AuthenticationRequestParameters = Executors.newFixedThreadPool(2);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        getSDKAppID = (int) timeUnit.toMillis(15L);
        getDeviceData = (int) timeUnit.toMillis(60L);
        int i11 = ChallengeResult;
        int i12 = i11 & 41;
        int i13 = -(-((i11 ^ 41) | i12));
        int i14 = (i12 ^ i13) + ((i13 & i12) << 1);
        getSDKEphemeralPublicKey = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        BuildConfig buildConfig = (BuildConfig) objArr[0];
        ImageView imageView = (ImageView) objArr[1];
        atd.c.getMessageVersion getmessageversion = (atd.c.getMessageVersion) objArr[2];
        int i11 = getSDKReferenceNumber;
        int i12 = i11 & 31;
        int i13 = (((~i12) & (i11 | 31)) - (~(-(-(i12 << 1))))) - 1;
        getSDKTransactionID = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
        if (imageView != null) {
            int i14 = i11 & 29;
            int i15 = ((i11 ^ 29) | i14) << 1;
            int i16 = -((i11 | 29) & (~i14));
            int i17 = (i15 & i16) + (i16 | i15);
            getSDKTransactionID = i17 % 128;
            if (i17 % 2 != 0) {
                throw null;
            }
            if (getmessageversion != null) {
                int i18 = Resources.getSystem().getDisplayMetrics().densityDpi;
                if (i18 <= 320) {
                    if (i18 <= 240) {
                        int iAuthenticationRequestParameters = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                        int iAuthenticationRequestParameters2 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                        int iAuthenticationRequestParameters3 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                        Object[] objArr2 = {buildConfig, imageView, new String[]{(String) atd.c.getMessageVersion.getSDKReferenceNumber(getErrorDetails.getSDKAppID.AuthenticationRequestParameters(), new Object[]{getmessageversion}, 998203758, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, -998203758, iAuthenticationRequestParameters3), getmessageversion.getSDKAppID(), getmessageversion.AuthenticationRequestParameters()}};
                        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
                        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 253704431, objArr2, -253704427, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
                        int i19 = getSDKReferenceNumber;
                        int i21 = i19 ^ 93;
                        int i22 = (i19 & 93) << 1;
                        getSDKTransactionID = ((i21 & i22) + (i22 | i21)) % 128;
                        return null;
                    }
                    getSDKReferenceNumber = (getSDKTransactionID + 3) % 128;
                    String sDKAppID2 = getmessageversion.getSDKAppID();
                    int iAuthenticationRequestParameters4 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters5 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters6 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    Object[] objArr3 = {buildConfig, imageView, new String[]{sDKAppID2, (String) atd.c.getMessageVersion.getSDKReferenceNumber(getErrorDetails.getSDKAppID.AuthenticationRequestParameters(), new Object[]{getmessageversion}, 998203758, iAuthenticationRequestParameters5, iAuthenticationRequestParameters4, -998203758, iAuthenticationRequestParameters6), getmessageversion.AuthenticationRequestParameters()}};
                    int sDKAppID3 = getSDKTransactionID.getSDKAppID.getSDKAppID();
                    getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 253704431, objArr3, -253704427, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID3, getSDKTransactionID.getSDKAppID.getSDKAppID());
                    int i23 = getSDKTransactionID + 9;
                    getSDKReferenceNumber = i23 % 128;
                    if (i23 % 2 != 0) {
                        return null;
                    }
                    throw null;
                }
                int i24 = getSDKTransactionID;
                int i25 = i24 & 77;
                int i26 = (i24 | 77) & (~i25);
                int i27 = -(-(i25 << 1));
                int i28 = (i26 & i27) + (i27 | i26);
                getSDKReferenceNumber = i28 % 128;
                if (i28 % 2 == 0) {
                    String[] strArr = new String[5];
                    strArr[0] = getmessageversion.AuthenticationRequestParameters();
                    strArr[0] = getmessageversion.getSDKAppID();
                    int iAuthenticationRequestParameters7 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters8 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters9 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    strArr[4] = (String) atd.c.getMessageVersion.getSDKReferenceNumber(getErrorDetails.getSDKAppID.AuthenticationRequestParameters(), new Object[]{getmessageversion}, 998203758, iAuthenticationRequestParameters8, iAuthenticationRequestParameters7, -998203758, iAuthenticationRequestParameters9);
                    int sDKAppID4 = getSDKTransactionID.getSDKAppID.getSDKAppID();
                    int sDKAppID5 = getSDKTransactionID.getSDKAppID.getSDKAppID();
                    getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 253704431, new Object[]{buildConfig, imageView, strArr}, -253704427, sDKAppID5, sDKAppID4, getSDKTransactionID.getSDKAppID.getSDKAppID());
                } else {
                    String strAuthenticationRequestParameters = getmessageversion.AuthenticationRequestParameters();
                    String sDKAppID6 = getmessageversion.getSDKAppID();
                    int iAuthenticationRequestParameters10 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters11 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters12 = getErrorDetails.getSDKAppID.AuthenticationRequestParameters();
                    Object[] objArr4 = {buildConfig, imageView, new String[]{strAuthenticationRequestParameters, sDKAppID6, (String) atd.c.getMessageVersion.getSDKReferenceNumber(getErrorDetails.getSDKAppID.AuthenticationRequestParameters(), new Object[]{getmessageversion}, 998203758, iAuthenticationRequestParameters11, iAuthenticationRequestParameters10, -998203758, iAuthenticationRequestParameters12)}};
                    int sDKAppID7 = getSDKTransactionID.getSDKAppID.getSDKAppID();
                    getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 253704431, objArr4, -253704427, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID7, getSDKTransactionID.getSDKAppID.getSDKAppID());
                }
                return null;
            }
        }
        int i29 = getSDKTransactionID + R.styleable.AppCompatTheme_viewInflaterClass;
        int i31 = (i29 ^ (-1)) + (i29 << 1);
        getSDKReferenceNumber = i31 % 128;
        if (i31 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        final BuildConfig buildConfig = (BuildConfig) objArr[0];
        final WeakReference weakReference = (WeakReference) objArr[1];
        final String str = (String) objArr[2];
        int i11 = getSDKTransactionID;
        getSDKReferenceNumber = ((i11 & 1) + (i11 | 1)) % 128;
        try {
            ((ImageView) weakReference.get()).setTag(str);
            int i12 = getSDKReferenceNumber;
            int i13 = i12 & 13;
            int i14 = -(-((i12 ^ 13) | i13));
            getSDKTransactionID = (((i13 | i14) << 1) - (i14 ^ i13)) % 128;
            buildConfig.AuthenticationRequestParameters.execute(new Runnable() { // from class: atd.d.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9114a.getSDKTransactionID(str, weakReference);
                }
            });
            int i15 = getSDKTransactionID + 31;
            getSDKReferenceNumber = i15 % 128;
            if (i15 % 2 != 0) {
                return null;
            }
            throw null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static /* synthetic */ Object getSDKReferenceNumber(int i11, int i12, Object[] objArr, int i13, int i14, int i15, int i16) {
        int i17 = ~i13;
        int i18 = (~(i17 | i15)) | i12;
        int i19 = i15 | i12 | i17;
        int i21 = i12 + i13 + i14 + (1159740906 * i11) + ((-617157175) * i16);
        int i22 = i21 * i21;
        int i23 = ((i12 * 934236018) - 2089811968) + (934236018 * i13) + (i18 * (-953110385)) + ((-953110385) * i19) + (953110385 * i17) + ((-18874368) * i14) + (1488977920 * i11) + (2111832064 * i16) + (2070937600 * i22);
        int i24 = (i12 * (-824977050)) + 1921657099 + (i13 * (-824977050)) + (i18 * (-923)) + (i19 * (-923)) + (i17 * 923) + (i14 * (-824977973)) + (i11 * (-135083378)) + (i16 * 1125239651) + (i22 * 298844160);
        switch (i23 + (i24 * i24 * 2098200576)) {
            case 1:
                return AuthenticationRequestParameters(objArr);
            case 2:
                int i25 = getSDKTransactionID;
                int i26 = i25 ^ R.styleable.AppCompatTheme_windowActionModeOverlay;
                int i27 = -(-((i25 & R.styleable.AppCompatTheme_windowActionModeOverlay) << 1));
                int i28 = (((i26 | i27) << 1) - (i27 ^ i26)) % 128;
                getSDKReferenceNumber = i28;
                int i29 = getDeviceData;
                getSDKTransactionID = (((((i28 ^ 19) | (i28 & 19)) << 1) - (~(-(((~i28) & 19) | (i28 & (-20)))))) - 1) % 128;
                return Integer.valueOf(i29);
            case 3:
                int i31 = getSDKTransactionID;
                int i32 = i31 & 17;
                int i33 = (i31 ^ 17) | i32;
                int i34 = ((i32 & i33) + (i33 | i32)) % 128;
                getSDKReferenceNumber = i34;
                int i35 = getSDKAppID;
                int i36 = i34 & 33;
                getSDKTransactionID = (((i34 | 33) & (~i36)) + (i36 << 1)) % 128;
                return Integer.valueOf(i35);
            case 4:
                return getSDKReferenceNumber(objArr);
            case 5:
                return getSDKTransactionID(objArr);
            case 6:
                return getSDKAppID(objArr);
            default:
                ImageView imageView = (ImageView) objArr[0];
                Bitmap bitmap = (Bitmap) objArr[1];
                int i37 = getSDKReferenceNumber;
                int i38 = i37 | 93;
                getSDKTransactionID = ((i38 << 1) - ((~(i37 & 93)) & i38)) % 128;
                imageView.setImageBitmap(bitmap);
                int i39 = getSDKReferenceNumber;
                int i41 = i39 ^ 13;
                int i42 = -(-((i39 & 13) << 1));
                getSDKTransactionID = (((i41 | i42) << 1) - (i42 ^ i41)) % 128;
                return null;
        }
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        BuildConfig buildConfig = (BuildConfig) objArr[0];
        String str = (String) objArr[1];
        WeakReference weakReference = (WeakReference) objArr[2];
        try {
            Object[] objArr2 = {buildConfig.getSDKTransactionID(new getTransactionStatus.getDeviceData().AuthenticationRequestParameters(str).getSDKAppID().AuthenticationRequestParameters())};
            byte[] bArr = (byte[]) getAdditionalDetails.getSDKTransactionID(timedout.AuthenticationRequestParameters.getSDKAppID(), timedout.AuthenticationRequestParameters.getSDKAppID(), timedout.AuthenticationRequestParameters.getSDKAppID(), timedout.AuthenticationRequestParameters.getSDKAppID(), objArr2, 580301817, -580301817);
            final ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null) {
                int i11 = getSDKReferenceNumber;
                int i12 = i11 | 27;
                getSDKTransactionID = (((i12 << 1) - (~(-((~(i11 & 27)) & i12)))) - 1) % 128;
                if (imageView.getTag().equals(str)) {
                    getSDKTransactionID = (getSDKReferenceNumber + 109) % 128;
                    final Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    imageView.post(new Runnable() { // from class: atd.d.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            BuildConfig.AuthenticationRequestParameters(imageView, bitmapDecodeByteArray);
                        }
                    });
                    int i13 = getSDKTransactionID;
                    getSDKReferenceNumber = ((((i13 & (-36)) | ((~i13) & 35)) - (~((i13 & 35) << 1))) - 1) % 128;
                }
            }
            int iIdentityHashCode = System.identityHashCode(buildConfig);
            int i14 = ~iIdentityHashCode;
            int i15 = (1578405759 & i14) | (iIdentityHashCode & (-1578405760));
            int i16 = 1578405759 & iIdentityHashCode;
            int i17 = ~((i15 & i16) | (i15 ^ i16));
            int i18 = ((i17 & (-1595265024)) | ((~i17) & (-1595265024)) | (1595265023 & i17)) * (-280);
            int i19 = (-2111651806) & i18;
            int i21 = (i19 - (~((i18 ^ (-2111651806)) | i19))) - 1;
            int i22 = 1578405759 & iIdentityHashCode;
            int i23 = (~i22) & (1578405759 | iIdentityHashCode);
            int i24 = ~((i22 & i23) | (i23 ^ i22));
            int i25 = (-51724507) ^ iIdentityHashCode;
            int i26 = (-51724507) & iIdentityHashCode;
            int i27 = ~((i25 & i26) | (i25 ^ i26));
            int i28 = (-2) - ((i21 - (~(((i24 & i27) | (i24 ^ i27)) * 140))) ^ (-1));
            int i29 = ~(((-16859265) & iIdentityHashCode) | ((-16859265) ^ iIdentityHashCode));
            int i31 = ~iIdentityHashCode;
            int i32 = 1578405759 & i31;
            int i33 = ((i31 | 1578405759) & (~i32)) | i32;
            int i34 = ~((i33 & 51724506) | (i33 ^ 51724506));
            int i35 = i29 & i34;
            int i36 = (i34 | i29) & (~i35);
            int i37 = (i36 & i35) | (i36 ^ i35);
            int i38 = i14 | (-51724507);
            int i39 = ~((i38 & (-1578405760)) | (i38 ^ (-1578405760)));
            int i41 = i37 & i39;
            int i42 = (i37 | i39) & (~i41);
            int i43 = ((i42 & i41) | (i42 ^ i41)) * 140;
            int i44 = ((~i43) & i28) | ((~i28) & i43);
            int i45 = -(-((i43 & i28) << 1));
            int i46 = (i44 ^ i45) + ((i45 & i44) << 1);
            int i47 = ~getSDKTransactionID.getSDKAppID.getSDKAppID();
            int i48 = ~(((-554574613) & i47) | ((-554574613) ^ i47));
            int i49 = -(-(((i48 & 1972561065) | (1972561065 ^ i48)) * (-933)));
            int i51 = ((((-1537444384) ^ i49) | ((-1537444384) & i49)) << 1) - ((i49 & 1537444383) | ((-1537444384) & (~i49)));
            int i52 = 1972561065 & i47;
            int i53 = (i47 | 1972561065) & (~i52);
            int i54 = ~((i53 & i52) | (i53 ^ i52));
            int i55 = ((i54 & (-1973348286)) | (1973348285 & i54) | ((~i54) & (-1973348286))) * 933;
            int i56 = ((~i55) & i51) | ((~i51) & i55);
            int i57 = (i55 & i51) << 1;
            int i58 = ((i56 | i57) << 1) - (i57 ^ i56);
            int i59 = i58 & 865909741;
            int i61 = -(-(865909741 | i58));
            if (i46 <= (i59 & i61) + (i61 | i59)) {
                return null;
            }
            throw null;
        } catch (IOException unused) {
            return null;
        }
    }

    private void getSDKAppID(WeakReference<ImageView> weakReference, String str) {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), -1845532748, new Object[]{this, weakReference, str}, 1845532754, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
    }

    @Override // atd.d.getDeviceData
    protected final int getSDKAppID() {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        return ((Integer) getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 1813389096, new Object[]{this}, -1813389093, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID())).intValue();
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        BuildConfig buildConfig = (BuildConfig) objArr[0];
        ImageView imageView = (ImageView) objArr[1];
        String[] strArr = (String[]) objArr[2];
        int i11 = getSDKReferenceNumber;
        getSDKTransactionID = ((-2) - (((i11 ^ R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) + ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) << 1)) ^ (-1))) % 128;
        int length = strArr.length;
        getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKTransactionID.getSDKAppID.getSDKAppID();
        int i12 = 0;
        while (i12 < 3) {
            int i13 = getSDKTransactionID;
            getSDKReferenceNumber = (((i13 ^ 22) + ((i13 & 22) << 1)) - 1) % 128;
            String str = strArr[i12];
            if (str != null) {
                getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), -1845532748, new Object[]{buildConfig, new WeakReference(imageView), str}, 1845532754, getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID());
                int i14 = getSDKReferenceNumber;
                getSDKTransactionID = (((i14 & 5) - (~(i14 | 5))) - 1) % 128;
                return null;
            }
            int i15 = i12 & 1;
            int i16 = (i12 | 1) & (~i15);
            int i17 = i15 << 1;
            i12 = ((i16 & i17) << 1) + (i16 ^ i17);
            getSDKReferenceNumber = (((i13 | 103) << 1) - (i13 ^ 103)) % 128;
        }
        int i18 = getSDKReferenceNumber;
        int i19 = ((i18 ^ 77) - (~((i18 & 77) << 1))) - 1;
        getSDKTransactionID = i19 % 128;
        if (i19 % 2 != 0) {
            int i21 = 88 / 0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AuthenticationRequestParameters(ImageView imageView, Bitmap bitmap) {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), -2011955503, new Object[]{imageView, bitmap}, 2011955503, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getSDKTransactionID(String str, WeakReference weakReference) {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), -300254323, new Object[]{this, str, weakReference}, 300254328, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
    }

    public final void getSDKTransactionID(ImageView imageView, atd.c.getMessageVersion getmessageversion) {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 1714904638, new Object[]{this, imageView, getmessageversion}, -1714904637, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
    }

    private void getSDKReferenceNumber(ImageView imageView, String... strArr) {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 253704431, new Object[]{this, imageView, strArr}, -253704427, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID());
    }

    @Override // atd.d.getDeviceData
    protected final int getSDKReferenceNumber() {
        int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
        int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
        return ((Integer) getSDKReferenceNumber(getSDKTransactionID.getSDKAppID.getSDKAppID(), 1924310321, new Object[]{this}, -1924310319, sDKAppID2, sDKAppID, getSDKTransactionID.getSDKAppID.getSDKAppID())).intValue();
    }
}
