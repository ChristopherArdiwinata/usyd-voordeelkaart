package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.p9;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p9<MessageType extends p9<MessageType, BuilderType>, BuilderType extends o9<MessageType, BuilderType>> implements jc {
    protected int zza = 0;

    protected static void h(Iterable iterable, List list) {
        o9.m(iterable, list);
    }

    @Override // com.google.android.gms.internal.measurement.jc
    public final fa b() {
        try {
            int iA = a();
            fa faVar = fa.f15368b;
            byte[] bArr = new byte[iA];
            int i11 = ja.f15464d;
            ia iaVar = new ia(bArr, 0, iA);
            c(iaVar);
            return ca.a(iaVar, bArr);
        } catch (IOException e11) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    public final byte[] f() {
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            int i11 = ja.f15464d;
            ia iaVar = new ia(bArr, 0, iA);
            c(iaVar);
            iaVar.e();
            return bArr;
        } catch (IOException e11) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    int g(uc ucVar) {
        throw null;
    }
}
