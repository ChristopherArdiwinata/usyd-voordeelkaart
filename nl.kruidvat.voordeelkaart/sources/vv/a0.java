package vv;

import android.os.Handler;
import android.os.Looper;
import com.adyen.checkout.components.core.Address;
import com.google.firebase.firestore.FirebaseFirestoreException;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.SortedSet;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f81968a = new SecureRandom();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sr.c<Void, Void> f81969b = new sr.c() { // from class: vv.w
        @Override // sr.c
        public final Object a(sr.j jVar) {
            return a0.d(jVar);
        }
    };

    public static /* synthetic */ Void d(sr.j jVar) throws Exception {
        if (jVar.p()) {
            return (Void) jVar.l();
        }
        Exception excI = i(jVar.k());
        if (excI instanceof FirebaseFirestoreException) {
            throw excI;
        }
        throw new FirebaseFirestoreException(excI.getMessage(), FirebaseFirestoreException.a.UNKNOWN, excI);
    }

    private static <T> T e(Iterator<T> it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static int f(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = bArr[i11] & 255;
            int i13 = bArr2[i11] & 255;
            if (i12 < i13) {
                return -1;
            }
            if (i12 > i13) {
                return 1;
            }
        }
        return Integer.compare(bArr.length, bArr2.length);
    }

    public static int g(com.google.protobuf.i iVar, com.google.protobuf.i iVar2) {
        int iMin = Math.min(iVar.size(), iVar2.size());
        for (int i11 = 0; i11 < iMin; i11++) {
            int iD = iVar.d(i11) & 255;
            int iD2 = iVar2.d(i11) & 255;
            if (iD < iD2) {
                return -1;
            }
            if (iD > iD2) {
                return 1;
            }
        }
        return Integer.compare(iVar.size(), iVar2.size());
    }

    public static int h(String str, String str2) {
        if (str == str2) {
            return 0;
        }
        int iMin = Math.min(str.length(), str2.length());
        for (int i11 = 0; i11 < iMin; i11++) {
            char cCharAt = str.charAt(i11);
            char cCharAt2 = str2.charAt(i11);
            if (cCharAt != cCharAt2) {
                return Character.isSurrogate(cCharAt) == Character.isSurrogate(cCharAt2) ? Character.compare(cCharAt, cCharAt2) : Character.isSurrogate(cCharAt) ? 1 : -1;
            }
        }
        return Integer.compare(str.length(), str2.length());
    }

    private static Exception i(Exception exc) {
        return exc instanceof StatusException ? m(((StatusException) exc).a()) : exc instanceof StatusRuntimeException ? m(((StatusRuntimeException) exc).a()) : exc;
    }

    public static void j(final RuntimeException runtimeException) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: vv.x
            @Override // java.lang.Runnable
            public final void run() {
                a0.c(runtimeException);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> void k(java.util.Iterator<T> r6, java.util.Iterator<T> r7, java.util.Comparator<? super T> r8, vv.k<T> r9, vv.k<T> r10) {
        /*
            java.lang.Object r0 = e(r6)
            java.lang.Object r1 = e(r7)
        L8:
            if (r0 != 0) goto Le
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L20
            if (r1 == 0) goto L20
            int r4 = r8.compare(r0, r1)
            if (r4 >= 0) goto L1b
            goto L26
        L1b:
            if (r4 <= 0) goto L1e
            goto L23
        L1e:
            r3 = r2
            goto L26
        L20:
            if (r0 == 0) goto L23
            goto L26
        L23:
            r5 = r3
            r3 = r2
            r2 = r5
        L26:
            if (r2 == 0) goto L30
            r9.accept(r1)
            java.lang.Object r1 = e(r7)
            goto L8
        L30:
            if (r3 == 0) goto L3a
            r10.accept(r0)
            java.lang.Object r0 = e(r6)
            goto L8
        L3a:
            java.lang.Object r0 = e(r6)
            java.lang.Object r1 = e(r7)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: vv.a0.k(java.util.Iterator, java.util.Iterator, java.util.Comparator, vv.k, vv.k):void");
    }

    public static <T extends Comparable<T>> void l(SortedSet<T> sortedSet, SortedSet<T> sortedSet2, k<T> kVar, k<T> kVar2) {
        k(sortedSet.iterator(), sortedSet2.iterator(), sortedSet.comparator() != null ? sortedSet.comparator() : new Comparator() { // from class: vv.y
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Comparable) obj).compareTo((Comparable) obj2);
            }
        }, kVar, kVar2);
    }

    public static FirebaseFirestoreException m(io.grpc.x xVar) {
        StatusException statusExceptionC = xVar.c();
        return new FirebaseFirestoreException(statusExceptionC.getMessage(), FirebaseFirestoreException.a.c(xVar.m().c()), statusExceptionC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> Map<K, V> n(Map<K, V> map, int i11, final Comparator<V> comparator) {
        if (map.size() <= i11) {
            return map;
        }
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new Comparator() { // from class: vv.z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return comparator.compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
            }
        });
        HashMap map2 = new HashMap();
        for (int i12 = 0; i12 < i11; i12++) {
            map2.put(((Map.Entry) arrayList.get(i12)).getKey(), ((Map.Entry) arrayList.get(i12)).getValue());
        }
        return map2;
    }

    public static StringBuilder o(CharSequence charSequence, int i11, CharSequence charSequence2) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 != 0) {
            sb2.append(charSequence);
            for (int i12 = 1; i12 < i11; i12++) {
                sb2.append(charSequence2);
                sb2.append(charSequence);
            }
        }
        return sb2;
    }

    public static String p(com.google.protobuf.i iVar) {
        int size = iVar.size();
        StringBuilder sb2 = new StringBuilder(size * 2);
        for (int i11 = 0; i11 < size; i11++) {
            byte bD = iVar.d(i11);
            sb2.append(Character.forDigit((bD & 255) >>> 4, 16));
            sb2.append(Character.forDigit(bD & 15, 16));
        }
        return sb2.toString();
    }

    public static String q(Object obj) {
        return obj == null ? Address.ADDRESS_NULL_PLACEHOLDER : obj.getClass().getName();
    }

    public static sr.c<Void, Void> r() {
        return f81969b;
    }

    public static /* synthetic */ void c(RuntimeException runtimeException) {
        throw runtimeException;
    }
}
