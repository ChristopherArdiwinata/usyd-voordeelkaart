package com.google.firebase.firestore;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: VectorValue.java */
/* JADX INFO: loaded from: classes4.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f19079a;

    @NonNull
    public double[] a() {
        return (double[]) this.f19079a.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f19079a, ((g0) obj).f19079a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f19079a);
    }
}
