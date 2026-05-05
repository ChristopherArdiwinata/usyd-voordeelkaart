package com.adyen.threeds2.internal.deviceinfo.parameter;

import android.app.Application;
import b7.d;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/DefaultPermissionChecker;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/PermissionChecker;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "checkPermission", "", "permission", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DefaultPermissionChecker implements PermissionChecker {
    private static int getSDKAppID = 0;
    private static int getSDKTransactionID = 1;
    private final Application getSDKReferenceNumber;

    public DefaultPermissionChecker(Application application) {
        s.i(application, "");
        this.getSDKReferenceNumber = application;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.PermissionChecker
    public final boolean getSDKAppID(String str) {
        int i11 = getSDKAppID;
        int i12 = ((i11 | 93) << 1) - (i11 ^ 93);
        getSDKTransactionID = i12 % 128;
        if (i12 % 2 == 0) {
            s.i(str, "");
            d.b(this.getSDKReferenceNumber, str);
            throw null;
        }
        s.i(str, "");
        if (d.b(this.getSDKReferenceNumber, str) != 0) {
            getSDKTransactionID = (getSDKAppID + 49) % 128;
            return false;
        }
        int i13 = getSDKTransactionID;
        int i14 = (-2) - (((i13 & R.styleable.AppCompatTheme_viewInflaterClass) + (i13 | R.styleable.AppCompatTheme_viewInflaterClass)) ^ (-1));
        int i15 = i14 % 128;
        getSDKAppID = i15;
        boolean z11 = i14 % 2 == 0;
        int i16 = (i15 ^ 22) + ((i15 & 22) << 1);
        getSDKTransactionID = ((i16 ^ (-1)) + (i16 << 1)) % 128;
        return z11;
    }
}
