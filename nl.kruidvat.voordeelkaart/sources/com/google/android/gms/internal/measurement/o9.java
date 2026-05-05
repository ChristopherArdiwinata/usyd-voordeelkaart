package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.p9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o9<MessageType extends p9<MessageType, BuilderType>, BuilderType extends o9<MessageType, BuilderType>> implements ic {
    private static void j(List list, int i11) {
        int size = list.size() - i11;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i11) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    protected static void m(Iterable iterable, List list) {
        byte[] bArr = nb.f15561b;
        iterable.getClass();
        if (iterable instanceof tb) {
            List listZza = ((tb) iterable).zza();
            tb tbVar = (tb) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    int size2 = tbVar.size() - size;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    int size3 = tbVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        tbVar.remove(size3);
                    }
                } else if (obj instanceof fa) {
                    tbVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    fa.h(bArr2, 0, bArr2.length);
                    tbVar.zzb();
                } else {
                    tbVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof qc) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof sc) {
                ((sc) list).c(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    j(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i11 = 0; i11 < size6; i11++) {
            Object obj3 = list2.get(i11);
            if (obj3 == null) {
                j(list, size5);
            }
            list.add(obj3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ic
    public final /* synthetic */ ic D0(byte[] bArr, oa oaVar) throws zzmr {
        return l(bArr, 0, bArr.length, oaVar);
    }

    @Override // com.google.android.gms.internal.measurement.ic
    public final /* synthetic */ ic d0(byte[] bArr) throws zzmr {
        return k(bArr, 0, bArr.length);
    }

    public abstract o9 k(byte[] bArr, int i11, int i12) throws zzmr;

    public abstract o9 l(byte[] bArr, int i11, int i12, oa oaVar) throws zzmr;
}
