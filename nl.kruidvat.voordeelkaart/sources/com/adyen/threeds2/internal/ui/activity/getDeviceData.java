package com.adyen.threeds2.internal.ui.activity;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.o;
import atd.g.AuthenticationRequestParameters;
import com.adyen.threeds2.R;

/* JADX INFO: loaded from: classes3.dex */
public final class getDeviceData extends o {
    private static int AuthenticationRequestParameters = 0;
    private static int getSDKReferenceNumber = 1;

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        getDeviceData getdevicedata = new getDeviceData();
        int i11 = getSDKReferenceNumber + 43;
        AuthenticationRequestParameters = i11 % 128;
        if (i11 % 2 == 0) {
            return getdevicedata;
        }
        throw null;
    }

    public static /* synthetic */ Object getDeviceData(int i11, int i12, int i13, int i14, Object[] objArr, int i15, int i16) {
        int i17 = i12 | i15;
        int i18 = ~((~i15) | i12);
        int i19 = ~i12;
        int i21 = i18 | (~(i19 | i14 | i15));
        int i22 = (~(i15 | i19)) | i14;
        int i23 = i12 + i14 + i16 + (2127773517 * i11) + (1026174006 * i13);
        int i24 = i23 * i23;
        int i25 = (i12 * (-484454144)) + 743702528 + ((-484454144) * i14) + (i17 * (-1605095679)) + (1605095679 * i21) + ((-1605095679) * i22) + ((-2089549824) * i16) + (367263744 * i11) + ((-1434976256) * i13) + (1105526784 * i24);
        int i26 = (i12 * 21308160) + 1622758390 + (i14 * 21308160) + (i17 * 947) + (i21 * (-947)) + (i22 * 947) + (i16 * 21309107) + (i11 * 1708896471) + (i13 * 664464834) + (i24 * 287244288);
        if (i25 + (i26 * i26 * 966983680) == 1) {
            return AuthenticationRequestParameters(objArr);
        }
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        getdevicedata.getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getdevicedata.setCancelable(false);
        View viewInflate = layoutInflater.inflate(R.layout.a3ds2_widget_progress_dialog, viewGroup, false);
        int i27 = AuthenticationRequestParameters;
        int i28 = i27 & R.styleable.AppCompatTheme_tooltipFrameBackground;
        int i29 = -(-((i27 ^ R.styleable.AppCompatTheme_tooltipFrameBackground) | i28));
        getSDKReferenceNumber = ((i28 & i29) + (i29 | i28)) % 128;
        return viewInflate;
    }

    public static getDeviceData getSDKReferenceNumber() {
        int deviceData = AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData();
        int deviceData2 = AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData();
        return (getDeviceData) getDeviceData(AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData(), -1616448390, AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData(), 1616448391, new Object[0], deviceData, deviceData2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int deviceData = AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData();
        int deviceData2 = AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData();
        return (View) getDeviceData(AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData(), 224690725, AuthenticationRequestParameters.getSDKReferenceNumber.getDeviceData(), -224690725, new Object[]{this, layoutInflater, viewGroup, bundle}, deviceData, deviceData2);
    }
}
