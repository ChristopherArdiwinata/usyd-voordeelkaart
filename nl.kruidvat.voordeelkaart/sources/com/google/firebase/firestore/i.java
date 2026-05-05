package com.google.firebase.firestore;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: FieldValue.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f19080a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f19081b = new e();

    /* JADX INFO: compiled from: FieldValue.java */
    static class a extends i {
        List<Object> c() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: FieldValue.java */
    static class b extends i {
        List<Object> c() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: FieldValue.java */
    static class c extends i {
        c() {
        }

        @Override // com.google.firebase.firestore.i
        String a() {
            return "FieldValue.delete";
        }
    }

    /* JADX INFO: compiled from: FieldValue.java */
    static class d extends i {
        Number c() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: FieldValue.java */
    static class e extends i {
        e() {
        }

        @Override // com.google.firebase.firestore.i
        String a() {
            return "FieldValue.serverTimestamp";
        }
    }

    i() {
    }

    @NonNull
    public static i b() {
        return f19081b;
    }

    abstract String a();
}
