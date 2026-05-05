package jf0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0017B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"Ljf0/j0;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()Ljf0/j0;", "b", "segment", "c", "(Ljf0/j0;)Ljf0/j0;", "byteCount", "e", "(I)Ljf0/j0;", "Ll30/j0;", "a", "sink", "f", "(Ljf0/j0;I)V", "[B", "I", "Z", "Ljf0/j0;", "next", "g", "prev", "h", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int pos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int limit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public j0 next;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public j0 prev;

    public j0() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void a() {
        int i11;
        j0 j0Var = this.prev;
        if (j0Var == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.s.f(j0Var);
        if (j0Var.owner) {
            int i12 = this.limit - this.pos;
            j0 j0Var2 = this.prev;
            kotlin.jvm.internal.s.f(j0Var2);
            int i13 = 8192 - j0Var2.limit;
            j0 j0Var3 = this.prev;
            kotlin.jvm.internal.s.f(j0Var3);
            if (j0Var3.shared) {
                i11 = 0;
            } else {
                j0 j0Var4 = this.prev;
                kotlin.jvm.internal.s.f(j0Var4);
                i11 = j0Var4.pos;
            }
            if (i12 > i13 + i11) {
                return;
            }
            j0 j0Var5 = this.prev;
            kotlin.jvm.internal.s.f(j0Var5);
            f(j0Var5, i12);
            b();
            k0.b(this);
        }
    }

    public final j0 b() {
        j0 j0Var = this.next;
        if (j0Var == this) {
            j0Var = null;
        }
        j0 j0Var2 = this.prev;
        kotlin.jvm.internal.s.f(j0Var2);
        j0Var2.next = this.next;
        j0 j0Var3 = this.next;
        kotlin.jvm.internal.s.f(j0Var3);
        j0Var3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return j0Var;
    }

    public final j0 c(j0 segment) {
        kotlin.jvm.internal.s.i(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        j0 j0Var = this.next;
        kotlin.jvm.internal.s.f(j0Var);
        j0Var.prev = segment;
        this.next = segment;
        return segment;
    }

    public final j0 d() {
        this.shared = true;
        return new j0(this.data, this.pos, this.limit, true, false);
    }

    public final j0 e(int byteCount) {
        j0 j0VarC;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            j0VarC = d();
        } else {
            j0VarC = k0.c();
            byte[] bArr = this.data;
            byte[] bArr2 = j0VarC.data;
            int i11 = this.pos;
            kotlin.collections.n.o(bArr, bArr2, 0, i11, i11 + byteCount, 2, null);
        }
        j0VarC.limit = j0VarC.pos + byteCount;
        this.pos += byteCount;
        j0 j0Var = this.prev;
        kotlin.jvm.internal.s.f(j0Var);
        j0Var.c(j0VarC);
        return j0VarC;
    }

    public final void f(j0 sink, int byteCount) {
        kotlin.jvm.internal.s.i(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.limit;
        if (i11 + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.pos;
            if ((i11 + byteCount) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            kotlin.collections.n.o(bArr, bArr, 0, i12, i11, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i13 = sink.limit;
        int i14 = this.pos;
        kotlin.collections.n.i(bArr2, bArr3, i13, i14, i14 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public j0(byte[] data, int i11, int i12, boolean z11, boolean z12) {
        kotlin.jvm.internal.s.i(data, "data");
        this.data = data;
        this.pos = i11;
        this.limit = i12;
        this.shared = z11;
        this.owner = z12;
    }
}
