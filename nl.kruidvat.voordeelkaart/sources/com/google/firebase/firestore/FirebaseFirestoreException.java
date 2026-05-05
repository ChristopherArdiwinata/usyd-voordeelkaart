package com.google.firebase.firestore;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseFirestoreException extends FirebaseException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final a f19063a;

    public enum a {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private static final SparseArray<a> STATUS_LIST = b();
        private final int value;

        a(int i11) {
            this.value = i11;
        }

        private static SparseArray<a> b() {
            SparseArray<a> sparseArray = new SparseArray<>();
            for (a aVar : values()) {
                a aVar2 = sparseArray.get(aVar.d());
                if (aVar2 != null) {
                    throw new IllegalStateException("Code value duplication between " + aVar2 + "&" + aVar.name());
                }
                sparseArray.put(aVar.d(), aVar);
            }
            return sparseArray;
        }

        @NonNull
        public static a c(int i11) {
            return STATUS_LIST.get(i11, UNKNOWN);
        }

        public int d() {
            return this.value;
        }
    }

    public FirebaseFirestoreException(@NonNull String str, @NonNull a aVar) {
        super(str);
        vv.s.c(str, "Provided message must not be null.");
        vv.b.c(aVar != a.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f19063a = (a) vv.s.c(aVar, "Provided code must not be null.");
    }

    public FirebaseFirestoreException(@NonNull String str, @NonNull a aVar, Throwable th2) {
        super(str, th2);
        vv.s.c(str, "Provided message must not be null.");
        vv.b.c(aVar != a.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f19063a = (a) vv.s.c(aVar, "Provided code must not be null.");
    }
}
