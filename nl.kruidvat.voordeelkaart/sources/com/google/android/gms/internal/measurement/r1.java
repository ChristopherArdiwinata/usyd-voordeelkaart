package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r1 extends n0 implements t1 {
    r1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void beginAdUnitExposure(String str, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeLong(j11);
        C(23, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        p0.c(parcelA, bundle);
        C(9, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void endAdUnitExposure(String str, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeLong(j11);
        C(24, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void generateEventId(w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, w1Var);
        C(22, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getCachedAppInstanceId(w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, w1Var);
        C(19, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getConditionalUserProperties(String str, String str2, w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        p0.d(parcelA, w1Var);
        C(10, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getCurrentScreenClass(w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, w1Var);
        C(17, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getCurrentScreenName(w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, w1Var);
        C(16, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getGmpAppId(w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, w1Var);
        C(21, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getMaxUserProperties(String str, w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        p0.d(parcelA, w1Var);
        C(6, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void getUserProperties(String str, String str2, boolean z11, w1 w1Var) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i11 = p0.f15593b;
        parcelA.writeInt(z11 ? 1 : 0);
        p0.d(parcelA, w1Var);
        C(5, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void initialize(sq.b bVar, f2 f2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, bVar);
        p0.c(parcelA, f2Var);
        parcelA.writeLong(j11);
        C(1, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void logEvent(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        p0.c(parcelA, bundle);
        parcelA.writeInt(z11 ? 1 : 0);
        parcelA.writeInt(z12 ? 1 : 0);
        parcelA.writeLong(j11);
        C(2, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void logHealthData(int i11, String str, sq.b bVar, sq.b bVar2, sq.b bVar3) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeInt(5);
        parcelA.writeString(str);
        p0.d(parcelA, bVar);
        p0.d(parcelA, bVar2);
        p0.d(parcelA, bVar3);
        C(33, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityCreatedByScionActivityInfo(h2 h2Var, Bundle bundle, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        p0.c(parcelA, bundle);
        parcelA.writeLong(j11);
        C(53, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityDestroyedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeLong(j11);
        C(54, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityPausedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeLong(j11);
        C(55, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityResumedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeLong(j11);
        C(56, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivitySaveInstanceStateByScionActivityInfo(h2 h2Var, w1 w1Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        p0.d(parcelA, w1Var);
        parcelA.writeLong(j11);
        C(57, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityStartedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeLong(j11);
        C(51, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void onActivityStoppedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeLong(j11);
        C(52, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void registerOnMeasurementEventListener(c2 c2Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, c2Var);
        C(35, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void retrieveAndUploadBatches(z1 z1Var) throws RemoteException {
        Parcel parcelA = A();
        p0.d(parcelA, z1Var);
        C(58, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setConditionalUserProperty(Bundle bundle, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, bundle);
        parcelA.writeLong(j11);
        C(8, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setConsentThirdParty(Bundle bundle, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, bundle);
        parcelA.writeLong(j11);
        C(45, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setCurrentScreenByScionActivityInfo(h2 h2Var, String str, String str2, long j11) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, h2Var);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeLong(j11);
        C(50, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setDataCollectionEnabled(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = p0.f15593b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(39, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setMeasurementEnabled(boolean z11, long j11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = p0.f15593b;
        parcelA.writeInt(z11 ? 1 : 0);
        parcelA.writeLong(j11);
        C(11, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setUserId(String str, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeLong(j11);
        C(7, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.t1
    public final void setUserProperty(String str, String str2, sq.b bVar, boolean z11, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        p0.d(parcelA, bVar);
        parcelA.writeInt(z11 ? 1 : 0);
        parcelA.writeLong(j11);
        C(4, parcelA);
    }
}
