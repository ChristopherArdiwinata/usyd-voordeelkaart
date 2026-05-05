package io.grpc.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: compiled from: CompositeReadableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
public class v extends io.grpc.internal.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f<Void> f39551f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f<Void> f39552g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f<byte[]> f39553h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f<ByteBuffer> f39554i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final g<OutputStream> f39555j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque<y1> f39556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Deque<y1> f39557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<y1> f39559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39560e;

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    class a implements f<Void> {
        a() {
        }

        @Override // io.grpc.internal.v.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(y1 y1Var, int i11, Void r32, int i12) {
            return y1Var.readUnsignedByte();
        }
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    class b implements f<Void> {
        b() {
        }

        @Override // io.grpc.internal.v.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(y1 y1Var, int i11, Void r32, int i12) {
            y1Var.skipBytes(i11);
            return 0;
        }
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    class c implements f<byte[]> {
        c() {
        }

        @Override // io.grpc.internal.v.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(y1 y1Var, int i11, byte[] bArr, int i12) {
            y1Var.p1(bArr, i12, i11);
            return i12 + i11;
        }
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    class d implements f<ByteBuffer> {
        d() {
        }

        @Override // io.grpc.internal.v.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(y1 y1Var, int i11, ByteBuffer byteBuffer, int i12) {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + i11);
            y1Var.L0(byteBuffer);
            byteBuffer.limit(iLimit);
            return 0;
        }
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    class e implements g<OutputStream> {
        e() {
        }

        @Override // io.grpc.internal.v.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(y1 y1Var, int i11, OutputStream outputStream, int i12) throws IOException {
            y1Var.C1(outputStream, i11);
            return 0;
        }
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    private interface f<T> extends g<T> {
    }

    /* JADX INFO: compiled from: CompositeReadableBuffer.java */
    private interface g<T> {
        int a(y1 y1Var, int i11, T t11, int i12) throws IOException;
    }

    public v(int i11) {
        this.f39559d = new ArrayDeque(2);
        this.f39556a = new ArrayDeque(i11);
    }

    private void g() {
        if (!this.f39560e) {
            this.f39556a.remove().close();
            return;
        }
        this.f39557b.add(this.f39556a.remove());
        y1 y1VarPeek = this.f39556a.peek();
        if (y1VarPeek != null) {
            y1VarPeek.u1();
        }
    }

    private void k() {
        if (this.f39556a.peek().n() == 0) {
            g();
        }
    }

    private void s(y1 y1Var) {
        if (!(y1Var instanceof v)) {
            this.f39556a.add(y1Var);
            this.f39558c += y1Var.n();
            return;
        }
        v vVar = (v) y1Var;
        while (!vVar.f39556a.isEmpty()) {
            this.f39556a.add(vVar.f39556a.remove());
        }
        this.f39558c += vVar.f39558c;
        vVar.f39558c = 0;
        vVar.close();
    }

    private <T> int u(g<T> gVar, int i11, T t11, int i12) throws IOException {
        e(i11);
        if (!this.f39556a.isEmpty()) {
            k();
        }
        while (i11 > 0 && !this.f39556a.isEmpty()) {
            y1 y1VarPeek = this.f39556a.peek();
            int iMin = Math.min(i11, y1VarPeek.n());
            i12 = gVar.a(y1VarPeek, iMin, t11, i12);
            i11 -= iMin;
            this.f39558c -= iMin;
            k();
        }
        if (i11 <= 0) {
            return i12;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private <T> int z(f<T> fVar, int i11, T t11, int i12) {
        try {
            return u(fVar, i11, t11, i12);
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // io.grpc.internal.y1
    public void C1(OutputStream outputStream, int i11) throws IOException {
        u(f39555j, i11, outputStream, 0);
    }

    @Override // io.grpc.internal.y1
    public void L0(ByteBuffer byteBuffer) {
        z(f39554i, byteBuffer.remaining(), byteBuffer, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.grpc.internal.y1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.grpc.internal.y1] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.grpc.internal.v] */
    /* JADX WARN: Type inference failed for: r1v3, types: [io.grpc.internal.v] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // io.grpc.internal.y1
    public y1 N(int i11) {
        y1 y1VarPoll;
        int i12;
        y1 y1VarN;
        ?? r12;
        ?? r02;
        if (i11 <= 0) {
            return z1.a();
        }
        e(i11);
        this.f39558c -= i11;
        ?? r03 = 0;
        ?? vVar = 0;
        while (true) {
            y1 y1VarPeek = this.f39556a.peek();
            int iN = y1VarPeek.n();
            if (iN > i11) {
                y1VarN = y1VarPeek.N(i11);
                i12 = 0;
            } else {
                if (this.f39560e) {
                    y1VarPoll = y1VarPeek.N(iN);
                    g();
                } else {
                    y1VarPoll = this.f39556a.poll();
                }
                y1 y1Var = y1VarPoll;
                i12 = i11 - iN;
                y1VarN = y1Var;
            }
            if (r03 == 0) {
                r02 = y1VarN;
                r12 = vVar;
            } else {
                if (vVar == 0) {
                    vVar = new v(i12 != 0 ? Math.min(this.f39556a.size() + 2, 16) : 2);
                    vVar.f(r03);
                    r03 = vVar;
                }
                vVar.f(y1VarN);
                r02 = r03;
                r12 = vVar;
            }
            if (i12 <= 0) {
                return r02;
            }
            i11 = i12;
            r03 = r02;
            vVar = r12;
        }
    }

    @Override // io.grpc.internal.b, io.grpc.internal.y1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (!this.f39556a.isEmpty()) {
            this.f39556a.remove().close();
        }
        if (this.f39557b != null) {
            while (!this.f39557b.isEmpty()) {
                this.f39557b.remove().close();
            }
        }
    }

    public void f(y1 y1Var) {
        boolean z11 = this.f39560e && this.f39556a.isEmpty();
        s(y1Var);
        if (z11) {
            this.f39556a.peek().u1();
        }
    }

    @Override // io.grpc.internal.b, io.grpc.internal.y1
    public boolean markSupported() {
        Iterator<y1> it = this.f39556a.iterator();
        while (it.hasNext()) {
            if (!it.next().markSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.grpc.internal.y1
    public int n() {
        return this.f39558c;
    }

    @Override // io.grpc.internal.y1
    public void p1(byte[] bArr, int i11, int i12) {
        z(f39553h, i12, bArr, i11);
    }

    @Override // io.grpc.internal.y1
    public int readUnsignedByte() {
        return z(f39551f, 1, null, 0);
    }

    @Override // io.grpc.internal.b, io.grpc.internal.y1
    public void reset() {
        if (!this.f39560e) {
            throw new InvalidMarkException();
        }
        y1 y1VarPeek = this.f39556a.peek();
        if (y1VarPeek != null) {
            int iN = y1VarPeek.n();
            y1VarPeek.reset();
            this.f39558c += y1VarPeek.n() - iN;
        }
        while (true) {
            y1 y1VarPollLast = this.f39557b.pollLast();
            if (y1VarPollLast == null) {
                return;
            }
            y1VarPollLast.reset();
            this.f39556a.addFirst(y1VarPollLast);
            this.f39558c += y1VarPollLast.n();
        }
    }

    @Override // io.grpc.internal.y1
    public void skipBytes(int i11) {
        z(f39552g, i11, null, 0);
    }

    @Override // io.grpc.internal.b, io.grpc.internal.y1
    public void u1() {
        if (this.f39557b == null) {
            this.f39557b = new ArrayDeque(Math.min(this.f39556a.size(), 16));
        }
        while (!this.f39557b.isEmpty()) {
            this.f39557b.remove().close();
        }
        this.f39560e = true;
        y1 y1VarPeek = this.f39556a.peek();
        if (y1VarPeek != null) {
            y1VarPeek.u1();
        }
    }

    public v() {
        this.f39559d = new ArrayDeque(2);
        this.f39556a = new ArrayDeque();
    }
}
