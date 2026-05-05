package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.adyen.threeds2.R;
import java.util.HashMap;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s1 extends o0 implements t1 {
    public s1() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static t1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof t1 ? (t1) iInterfaceQueryLocalInterface : new r1(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.o0
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        w1 u1Var = null;
        z1 x1Var = null;
        w1 u1Var2 = null;
        w1 u1Var3 = null;
        w1 u1Var4 = null;
        w1 u1Var5 = null;
        c2 a2Var = null;
        c2 a2Var2 = null;
        c2 a2Var3 = null;
        w1 u1Var6 = null;
        w1 u1Var7 = null;
        w1 u1Var8 = null;
        w1 u1Var9 = null;
        w1 u1Var10 = null;
        w1 u1Var11 = null;
        e2 d2Var = null;
        w1 u1Var12 = null;
        w1 u1Var13 = null;
        w1 u1Var14 = null;
        w1 u1Var15 = null;
        w1 u1Var16 = null;
        switch (i11) {
            case 1:
                sq.b bVarA = b.a.A(parcel.readStrongBinder());
                f2 f2Var = (f2) p0.b(parcel, f2.CREATOR);
                long j11 = parcel.readLong();
                p0.f(parcel);
                initialize(bVarA, f2Var, j11);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) p0.b(parcel, Bundle.CREATOR);
                boolean zA = p0.a(parcel);
                boolean zA2 = p0.a(parcel);
                long j12 = parcel.readLong();
                p0.f(parcel);
                logEvent(string, string2, bundle, zA, zA2, j12);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var = iInterfaceQueryLocalInterface instanceof w1 ? (w1) iInterfaceQueryLocalInterface : new u1(strongBinder);
                }
                long j13 = parcel.readLong();
                p0.f(parcel);
                logEventAndBundle(string3, string4, bundle2, u1Var, j13);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                sq.b bVarA2 = b.a.A(parcel.readStrongBinder());
                boolean zA3 = p0.a(parcel);
                long j14 = parcel.readLong();
                p0.f(parcel);
                setUserProperty(string5, string6, bVarA2, zA3, j14);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA4 = p0.a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var16 = iInterfaceQueryLocalInterface2 instanceof w1 ? (w1) iInterfaceQueryLocalInterface2 : new u1(strongBinder2);
                }
                p0.f(parcel);
                getUserProperties(string7, string8, zA4, u1Var16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var15 = iInterfaceQueryLocalInterface3 instanceof w1 ? (w1) iInterfaceQueryLocalInterface3 : new u1(strongBinder3);
                }
                p0.f(parcel);
                getMaxUserProperties(string9, u1Var15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j15 = parcel.readLong();
                p0.f(parcel);
                setUserId(string10, j15);
                break;
            case 8:
                Bundle bundle3 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                p0.f(parcel);
                setConditionalUserProperty(bundle3, j16);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                p0.f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var14 = iInterfaceQueryLocalInterface4 instanceof w1 ? (w1) iInterfaceQueryLocalInterface4 : new u1(strongBinder4);
                }
                p0.f(parcel);
                getConditionalUserProperties(string13, string14, u1Var14);
                break;
            case 11:
                boolean zA5 = p0.a(parcel);
                long j17 = parcel.readLong();
                p0.f(parcel);
                setMeasurementEnabled(zA5, j17);
                break;
            case 12:
                long j18 = parcel.readLong();
                p0.f(parcel);
                resetAnalyticsData(j18);
                break;
            case 13:
                long j19 = parcel.readLong();
                p0.f(parcel);
                setMinimumSessionDuration(j19);
                break;
            case 14:
                long j21 = parcel.readLong();
                p0.f(parcel);
                setSessionTimeoutDuration(j21);
                break;
            case 15:
                sq.b bVarA3 = b.a.A(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j22 = parcel.readLong();
                p0.f(parcel);
                setCurrentScreen(bVarA3, string15, string16, j22);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var13 = iInterfaceQueryLocalInterface5 instanceof w1 ? (w1) iInterfaceQueryLocalInterface5 : new u1(strongBinder5);
                }
                p0.f(parcel);
                getCurrentScreenName(u1Var13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var12 = iInterfaceQueryLocalInterface6 instanceof w1 ? (w1) iInterfaceQueryLocalInterface6 : new u1(strongBinder6);
                }
                p0.f(parcel);
                getCurrentScreenClass(u1Var12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    d2Var = iInterfaceQueryLocalInterface7 instanceof e2 ? (e2) iInterfaceQueryLocalInterface7 : new d2(strongBinder7);
                }
                p0.f(parcel);
                setInstanceIdProvider(d2Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var11 = iInterfaceQueryLocalInterface8 instanceof w1 ? (w1) iInterfaceQueryLocalInterface8 : new u1(strongBinder8);
                }
                p0.f(parcel);
                getCachedAppInstanceId(u1Var11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var10 = iInterfaceQueryLocalInterface9 instanceof w1 ? (w1) iInterfaceQueryLocalInterface9 : new u1(strongBinder9);
                }
                p0.f(parcel);
                getAppInstanceId(u1Var10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var9 = iInterfaceQueryLocalInterface10 instanceof w1 ? (w1) iInterfaceQueryLocalInterface10 : new u1(strongBinder10);
                }
                p0.f(parcel);
                getGmpAppId(u1Var9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var8 = iInterfaceQueryLocalInterface11 instanceof w1 ? (w1) iInterfaceQueryLocalInterface11 : new u1(strongBinder11);
                }
                p0.f(parcel);
                generateEventId(u1Var8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j23 = parcel.readLong();
                p0.f(parcel);
                beginAdUnitExposure(string17, j23);
                break;
            case 24:
                String string18 = parcel.readString();
                long j24 = parcel.readLong();
                p0.f(parcel);
                endAdUnitExposure(string18, j24);
                break;
            case 25:
                sq.b bVarA4 = b.a.A(parcel.readStrongBinder());
                long j25 = parcel.readLong();
                p0.f(parcel);
                onActivityStarted(bVarA4, j25);
                break;
            case 26:
                sq.b bVarA5 = b.a.A(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                p0.f(parcel);
                onActivityStopped(bVarA5, j26);
                break;
            case 27:
                sq.b bVarA6 = b.a.A(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                long j27 = parcel.readLong();
                p0.f(parcel);
                onActivityCreated(bVarA6, bundle5, j27);
                break;
            case 28:
                sq.b bVarA7 = b.a.A(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                p0.f(parcel);
                onActivityDestroyed(bVarA7, j28);
                break;
            case 29:
                sq.b bVarA8 = b.a.A(parcel.readStrongBinder());
                long j29 = parcel.readLong();
                p0.f(parcel);
                onActivityPaused(bVarA8, j29);
                break;
            case 30:
                sq.b bVarA9 = b.a.A(parcel.readStrongBinder());
                long j31 = parcel.readLong();
                p0.f(parcel);
                onActivityResumed(bVarA9, j31);
                break;
            case 31:
                sq.b bVarA10 = b.a.A(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var7 = iInterfaceQueryLocalInterface12 instanceof w1 ? (w1) iInterfaceQueryLocalInterface12 : new u1(strongBinder12);
                }
                long j32 = parcel.readLong();
                p0.f(parcel);
                onActivitySaveInstanceState(bVarA10, u1Var7, j32);
                break;
            case 32:
                Bundle bundle6 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var6 = iInterfaceQueryLocalInterface13 instanceof w1 ? (w1) iInterfaceQueryLocalInterface13 : new u1(strongBinder13);
                }
                long j33 = parcel.readLong();
                p0.f(parcel);
                performAction(bundle6, u1Var6, j33);
                break;
            case 33:
                int i13 = parcel.readInt();
                String string19 = parcel.readString();
                sq.b bVarA11 = b.a.A(parcel.readStrongBinder());
                sq.b bVarA12 = b.a.A(parcel.readStrongBinder());
                sq.b bVarA13 = b.a.A(parcel.readStrongBinder());
                p0.f(parcel);
                logHealthData(i13, string19, bVarA11, bVarA12, bVarA13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    a2Var3 = iInterfaceQueryLocalInterface14 instanceof c2 ? (c2) iInterfaceQueryLocalInterface14 : new a2(strongBinder14);
                }
                p0.f(parcel);
                setEventInterceptor(a2Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    a2Var2 = iInterfaceQueryLocalInterface15 instanceof c2 ? (c2) iInterfaceQueryLocalInterface15 : new a2(strongBinder15);
                }
                p0.f(parcel);
                registerOnMeasurementEventListener(a2Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    a2Var = iInterfaceQueryLocalInterface16 instanceof c2 ? (c2) iInterfaceQueryLocalInterface16 : new a2(strongBinder16);
                }
                p0.f(parcel);
                unregisterOnMeasurementEventListener(a2Var);
                break;
            case 37:
                HashMap mapE = p0.e(parcel);
                p0.f(parcel);
                initForTests(mapE);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var5 = iInterfaceQueryLocalInterface17 instanceof w1 ? (w1) iInterfaceQueryLocalInterface17 : new u1(strongBinder17);
                }
                int i14 = parcel.readInt();
                p0.f(parcel);
                getTestFlag(u1Var5, i14);
                break;
            case 39:
                boolean zA6 = p0.a(parcel);
                p0.f(parcel);
                setDataCollectionEnabled(zA6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var4 = iInterfaceQueryLocalInterface18 instanceof w1 ? (w1) iInterfaceQueryLocalInterface18 : new u1(strongBinder18);
                }
                p0.f(parcel);
                isDataCollectionEnabled(u1Var4);
                break;
            case 41:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            default:
                return false;
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                Bundle bundle7 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                p0.f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                long j34 = parcel.readLong();
                p0.f(parcel);
                clearMeasurementEnabled(j34);
                break;
            case 44:
                Bundle bundle8 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                long j35 = parcel.readLong();
                p0.f(parcel);
                setConsent(bundle8, j35);
                break;
            case 45:
                Bundle bundle9 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                long j36 = parcel.readLong();
                p0.f(parcel);
                setConsentThirdParty(bundle9, j36);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var3 = iInterfaceQueryLocalInterface19 instanceof w1 ? (w1) iInterfaceQueryLocalInterface19 : new u1(strongBinder19);
                }
                p0.f(parcel);
                getSessionId(u1Var3);
                break;
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                Intent intent = (Intent) p0.b(parcel, Intent.CREATOR);
                p0.f(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                h2 h2Var = (h2) p0.b(parcel, h2.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j37 = parcel.readLong();
                p0.f(parcel);
                setCurrentScreenByScionActivityInfo(h2Var, string20, string21, j37);
                break;
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                h2 h2Var2 = (h2) p0.b(parcel, h2.CREATOR);
                long j38 = parcel.readLong();
                p0.f(parcel);
                onActivityStartedByScionActivityInfo(h2Var2, j38);
                break;
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                h2 h2Var3 = (h2) p0.b(parcel, h2.CREATOR);
                long j39 = parcel.readLong();
                p0.f(parcel);
                onActivityStoppedByScionActivityInfo(h2Var3, j39);
                break;
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                h2 h2Var4 = (h2) p0.b(parcel, h2.CREATOR);
                Bundle bundle10 = (Bundle) p0.b(parcel, Bundle.CREATOR);
                long j41 = parcel.readLong();
                p0.f(parcel);
                onActivityCreatedByScionActivityInfo(h2Var4, bundle10, j41);
                break;
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                h2 h2Var5 = (h2) p0.b(parcel, h2.CREATOR);
                long j42 = parcel.readLong();
                p0.f(parcel);
                onActivityDestroyedByScionActivityInfo(h2Var5, j42);
                break;
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                h2 h2Var6 = (h2) p0.b(parcel, h2.CREATOR);
                long j43 = parcel.readLong();
                p0.f(parcel);
                onActivityPausedByScionActivityInfo(h2Var6, j43);
                break;
            case R.styleable.AppCompatTheme_colorError /* 56 */:
                h2 h2Var7 = (h2) p0.b(parcel, h2.CREATOR);
                long j44 = parcel.readLong();
                p0.f(parcel);
                onActivityResumedByScionActivityInfo(h2Var7, j44);
                break;
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                h2 h2Var8 = (h2) p0.b(parcel, h2.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u1Var2 = iInterfaceQueryLocalInterface20 instanceof w1 ? (w1) iInterfaceQueryLocalInterface20 : new u1(strongBinder20);
                }
                long j45 = parcel.readLong();
                p0.f(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(h2Var8, u1Var2, j45);
                break;
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    x1Var = iInterfaceQueryLocalInterface21 instanceof z1 ? (z1) iInterfaceQueryLocalInterface21 : new x1(strongBinder21);
                }
                p0.f(parcel);
                retrieveAndUploadBatches(x1Var);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
