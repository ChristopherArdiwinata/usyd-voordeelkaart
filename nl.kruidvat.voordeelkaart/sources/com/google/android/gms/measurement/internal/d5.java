package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d5 extends com.google.android.gms.internal.measurement.n0 implements mr.d {
    d5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // mr.d
    public final mr.a D2(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        Parcel parcelW = w(21, parcelA);
        mr.a aVar = (mr.a) com.google.android.gms.internal.measurement.p0.b(parcelW, mr.a.CREATOR);
        parcelW.recycle();
        return aVar;
    }

    @Override // mr.d
    public final List F(String str, String str2, String str3, boolean z11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        int i11 = com.google.android.gms.internal.measurement.p0.f15593b;
        parcelA.writeInt(z11 ? 1 : 0);
        Parcel parcelW = w(15, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(ud.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // mr.d
    public final void F0(g0 g0Var, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, g0Var);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(1, parcelA);
    }

    @Override // mr.d
    public final void G0(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(6, parcelA);
    }

    @Override // mr.d
    public final void H0(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(26, parcelA);
    }

    @Override // mr.d
    public final void H2(Bundle bundle, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, bundle);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(19, parcelA);
    }

    @Override // mr.d
    public final void I(i iVar, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, iVar);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(12, parcelA);
    }

    @Override // mr.d
    public final byte[] M0(g0 g0Var, String str) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, g0Var);
        parcelA.writeString(str);
        Parcel parcelW = w(9, parcelA);
        byte[] bArrCreateByteArray = parcelW.createByteArray();
        parcelW.recycle();
        return bArrCreateByteArray;
    }

    @Override // mr.d
    public final void Q2(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(4, parcelA);
    }

    @Override // mr.d
    public final void S1(long j11, String str, String str2, String str3) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeLong(j11);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        C(10, parcelA);
    }

    @Override // mr.d
    public final void T0(ud udVar, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, udVar);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(2, parcelA);
    }

    @Override // mr.d
    public final void T1(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(18, parcelA);
    }

    @Override // mr.d
    public final void V2(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(27, parcelA);
    }

    @Override // mr.d
    public final List X2(String str, String str2, boolean z11, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i11 = com.google.android.gms.internal.measurement.p0.f15593b;
        parcelA.writeInt(z11 ? 1 : 0);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        Parcel parcelW = w(14, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(ud.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // mr.d
    public final void e2(ae aeVar, Bundle bundle, mr.g gVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        com.google.android.gms.internal.measurement.p0.c(parcelA, bundle);
        com.google.android.gms.internal.measurement.p0.d(parcelA, gVar);
        C(31, parcelA);
    }

    @Override // mr.d
    public final List g3(String str, String str2, ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        Parcel parcelW = w(16, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(i.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // mr.d
    public final String l1(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        Parcel parcelW = w(11, parcelA);
        String string = parcelW.readString();
        parcelW.recycle();
        return string;
    }

    @Override // mr.d
    public final List n0(String str, String str2, String str3) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        Parcel parcelW = w(17, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(i.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // mr.d
    public final void o3(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(20, parcelA);
    }

    @Override // mr.d
    public final void u0(ae aeVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        C(25, parcelA);
    }

    @Override // mr.d
    public final void w2(ae aeVar, g gVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        com.google.android.gms.internal.measurement.p0.c(parcelA, gVar);
        C(30, parcelA);
    }

    @Override // mr.d
    public final void y0(ae aeVar, mr.e0 e0Var, mr.j jVar) throws RemoteException {
        Parcel parcelA = A();
        com.google.android.gms.internal.measurement.p0.c(parcelA, aeVar);
        com.google.android.gms.internal.measurement.p0.c(parcelA, e0Var);
        com.google.android.gms.internal.measurement.p0.d(parcelA, jVar);
        C(29, parcelA);
    }
}
