package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.za;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class za<MessageType extends db<MessageType, BuilderType>, BuilderType extends za<MessageType, BuilderType>> extends o9<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db f15782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected db f15783b;

    protected za(MessageType messagetype) {
        this.f15782a = messagetype;
        if (messagetype.k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f15783b = messagetype.m();
    }

    private static void n(Object obj, Object obj2) {
        rc.a().b(obj.getClass()).c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean e() {
        return db.C(this.f15783b, false);
    }

    @Override // com.google.android.gms.internal.measurement.o9
    public final /* bridge */ /* synthetic */ o9 k(byte[] bArr, int i11, int i12) throws zzmr {
        oa oaVar = oa.f15579c;
        int i13 = rc.f15629d;
        u(bArr, 0, i12, oa.f15579c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.o9
    public final /* bridge */ /* synthetic */ o9 l(byte[] bArr, int i11, int i12, oa oaVar) throws zzmr {
        u(bArr, 0, i12, oaVar);
        return this;
    }

    protected final void o() {
        if (this.f15783b.k()) {
            return;
        }
        p();
    }

    protected void p() {
        db dbVarM = this.f15782a.m();
        n(dbVarM, this.f15783b);
        this.f15783b = dbVarM;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final za clone() {
        za zaVar = (za) this.f15782a.D(5, null, null);
        zaVar.f15783b = P0();
        return zaVar;
    }

    @Override // com.google.android.gms.internal.measurement.ic
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public MessageType P0() {
        if (!this.f15783b.k()) {
            return (MessageType) this.f15783b;
        }
        this.f15783b.o();
        return (MessageType) this.f15783b;
    }

    public final MessageType s() {
        MessageType messagetype = (MessageType) P0();
        if (messagetype.e()) {
            return messagetype;
        }
        throw new zzoh(messagetype);
    }

    public final za t(db dbVar) {
        if (!this.f15782a.equals(dbVar)) {
            if (!this.f15783b.k()) {
                p();
            }
            n(this.f15783b, dbVar);
        }
        return this;
    }

    public final za u(byte[] bArr, int i11, int i12, oa oaVar) throws zzmr {
        if (!this.f15783b.k()) {
            p();
        }
        try {
            rc.a().b(this.f15783b.getClass()).f(this.f15783b, bArr, 0, i12, new t9(oaVar));
            return this;
        } catch (zzmr e11) {
            throw e11;
        } catch (IOException e12) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
