package com.google.firebase.firestore;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MemoryCacheSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f19600a;

    @NonNull
    public t a() {
        return this.f19600a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        return a().equals(((s) obj).a());
    }

    public int hashCode() {
        return this.f19600a.hashCode();
    }

    public String toString() {
        return "MemoryCacheSettings{gcSettings=" + a() + "}";
    }
}
