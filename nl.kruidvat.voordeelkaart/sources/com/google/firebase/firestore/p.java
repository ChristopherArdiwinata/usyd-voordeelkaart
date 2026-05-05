package com.google.firebase.firestore;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: GeoPoint.java */
/* JADX INFO: loaded from: classes4.dex */
public class p implements Comparable<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f19422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f19423b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull p pVar) {
        int iB = bt.a.b(this.f19422a, pVar.f19422a);
        return iB == 0 ? bt.a.b(this.f19423b, pVar.f19423b) : iB;
    }

    public double b() {
        return this.f19422a;
    }

    public double c() {
        return this.f19423b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f19422a == pVar.f19422a && this.f19423b == pVar.f19423b;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f19422a);
        int i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f19423b);
        return (i11 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    @NonNull
    public String toString() {
        return "GeoPoint { latitude=" + this.f19422a + ", longitude=" + this.f19423b + " }";
    }
}
