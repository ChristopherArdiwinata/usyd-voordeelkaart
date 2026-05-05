package com.google.firebase.firestore;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Blob.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Comparable<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.protobuf.i f19064a;

    private a(com.google.protobuf.i iVar) {
        this.f19064a = iVar;
    }

    @NonNull
    public static a b(@NonNull com.google.protobuf.i iVar) {
        vv.s.c(iVar, "Provided ByteString must not be null.");
        return new a(iVar);
    }

    @NonNull
    public static a c(@NonNull byte[] bArr) {
        vv.s.c(bArr, "Provided bytes array must not be null.");
        return new a(com.google.protobuf.i.j(bArr));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull a aVar) {
        return vv.a0.g(this.f19064a, aVar.f19064a);
    }

    @NonNull
    public com.google.protobuf.i d() {
        return this.f19064a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && this.f19064a.equals(((a) obj).f19064a);
    }

    public int hashCode() {
        return this.f19064a.hashCode();
    }

    @NonNull
    public String toString() {
        return "Blob { bytes=" + vv.a0.p(this.f19064a) + " }";
    }
}
