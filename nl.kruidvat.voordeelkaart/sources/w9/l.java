package w9;

import android.database.SQLException;
import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import u9.c0;
import u9.d0;
import z30.p;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003 \u001d\u001fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJJ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2(\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJH\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2(\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fH\u0096@¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\u0005H\u0096@¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010)R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00106¨\u00068"}, d2 = {"Lw9/l;", "Lu9/d0;", "Lw9/m;", "Lw9/i;", "delegate", "", "isReadOnly", "<init>", "(Lw9/i;Z)V", "R", "Lu9/d0$a;", "type", "Lkotlin/Function2;", "Lu9/c0;", "Lkotlin/coroutines/Continuation;", "", "block", "o", "(Lu9/d0$a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "i", "(Lu9/d0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sql", "Lkotlin/Function1;", "Lfa/d;", "b", "(Ljava/lang/String;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "()V", "Lw9/i;", "k", "()Lw9/i;", "Z", "l", "()Z", "Lkotlin/collections/m;", "Lw9/l$c;", "Lkotlin/collections/m;", "transactionStack", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isRecycled", "m", "isRecycled", "Lfa/b;", "()Lfa/b;", "rawConnection", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l implements d0, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isReadOnly;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final kotlin.collections.m<c> transactionStack;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean _isRecycled;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lw9/l$a;", "Lfa/d;", "delegate", "<init>", "(Lw9/l;Lfa/d;)V", "", "index", "", "value", "Ll30/j0;", "t", "(I[B)V", "", "q", "(IJ)V", "", "T", "(ILjava/lang/String;)V", "v", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", "s1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "K1", "()Z", "reset", "()V", "close", "a", "Lfa/d;", "b", "J", "threadId", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements fa.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final fa.d delegate;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long threadId;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f83522c;

        public a(l lVar, fa.d delegate) {
            s.i(delegate, "delegate");
            this.f83522c = lVar;
            this.delegate = delegate;
            this.threadId = v9.d.b();
        }

        @Override // fa.d
        public boolean K1() {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.K1();
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public void T(int index, String value) {
            s.i(value, "value");
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.T(index, value);
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // fa.d, java.lang.AutoCloseable
        public void close() {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.close();
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // fa.d
        public byte[] getBlob(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.getBlob(index);
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public int getColumnCount() {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.getColumnCount();
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public String getColumnName(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.getColumnName(index);
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public long getLong(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.getLong(index);
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public boolean isNull(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.isNull(index);
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public void q(int index, long value) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.q(index, value);
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // fa.d
        public void reset() {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.reset();
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // fa.d
        public String s1(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                return this.delegate.s1(index);
            }
            fa.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // fa.d
        public void t(int index, byte[] value) {
            s.i(value, "value");
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.t(index, value);
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // fa.d
        public void v(int index) {
            if (this.f83522c.m()) {
                fa.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == v9.d.b()) {
                this.delegate.v(index);
            } else {
                fa.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lw9/l$b;", "T", "Lu9/c0;", "Lw9/m;", "<init>", "(Lw9/l;)V", "R", "", "sql", "Lkotlin/Function1;", "Lfa/d;", "block", "b", "(Ljava/lang/String;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfa/b;", "d", "()Lfa/b;", "rawConnection", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b<T> implements c0<T>, m {
        public b() {
        }

        @Override // u9.m
        public <R> Object b(String str, z30.l<? super fa.d, ? extends R> lVar, Continuation<? super R> continuation) {
            return l.this.b(str, lVar, continuation);
        }

        @Override // w9.m
        public fa.b d() {
            return l.this.d();
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lw9/l$c;", "", "", "id", "", "shouldRollback", "<init>", "(IZ)V", "a", "I", "()I", "b", "Z", "()Z", "setShouldRollback", "(Z)V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean shouldRollback;

        public c(int i11, boolean z11) {
            this.id = i11;
            this.shouldRollback = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldRollback() {
            return this.shouldRollback;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83526a;

        static {
            int[] iArr = new int[d0.a.values().length];
            try {
                iArr[d0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f83526a = iArr;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {543}, m = "beginTransaction")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f83529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f83530d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f83532f;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83530d = obj;
            this.f83532f |= Integer.MIN_VALUE;
            return l.this.i(null, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {543}, m = "endTransaction")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f83535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f83536d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f83538f;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83536d = obj;
            this.f83538f |= Integer.MIN_VALUE;
            return l.this.j(false, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {376, 380, 393, 393, 393}, m = "transaction")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g<R> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f83541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f83542d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f83544f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83542d = obj;
            this.f83544f |= Integer.MIN_VALUE;
            return l.this.o(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {554}, m = "usePrepared")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h<R> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f83547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f83548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f83549e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f83551g;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83549e = obj;
            this.f83551g |= Integer.MIN_VALUE;
            return l.this.b(null, null, this);
        }
    }

    public l(i delegate, boolean z11) {
        s.i(delegate, "delegate");
        this.delegate = delegate;
        this.isReadOnly = z11;
        this.transactionStack = new kotlin.collections.m<>();
        this._isRecycled = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(u9.d0.a r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof w9.l.e
            if (r0 == 0) goto L13
            r0 = r7
            w9.l$e r0 = (w9.l.e) r0
            int r1 = r0.f83532f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f83532f = r1
            goto L18
        L13:
            w9.l$e r0 = new w9.l$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f83530d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f83532f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f83529c
            o70.a r6 = (o70.a) r6
            java.lang.Object r1 = r0.f83528b
            u9.d0$a r1 = (u9.d0.a) r1
            java.lang.Object r0 = r0.f83527a
            w9.l r0 = (w9.l) r0
            l30.v.b(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            l30.v.b(r7)
            w9.i r7 = r5.delegate
            r0.f83527a = r5
            r0.f83528b = r6
            r0.f83529c = r7
            r0.f83532f = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            kotlin.collections.m<w9.l$c> r1 = r0.transactionStack     // Catch: java.lang.Throwable -> L7b
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L7b
            kotlin.collections.m<w9.l$c> r2 = r0.transactionStack     // Catch: java.lang.Throwable -> L7b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L7b
            if (r2 == 0) goto L93
            int[] r2 = w9.l.d.f83526a     // Catch: java.lang.Throwable -> L7b
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L7b
            r6 = r2[r6]     // Catch: java.lang.Throwable -> L7b
            if (r6 == r3) goto L8b
            r2 = 2
            if (r6 == r2) goto L83
            r2 = 3
            if (r6 != r2) goto L7d
            w9.i r6 = r0.delegate     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            fa.a.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L7b:
            r6 = move-exception
            goto Lbf
        L7d:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L7b
            r6.<init>()     // Catch: java.lang.Throwable -> L7b
            throw r6     // Catch: java.lang.Throwable -> L7b
        L83:
            w9.i r6 = r0.delegate     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN IMMEDIATE TRANSACTION"
            fa.a.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L8b:
            w9.i r6 = r0.delegate     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN DEFERRED TRANSACTION"
            fa.a.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L93:
            w9.i r6 = r0.delegate     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            r2.<init>()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "SAVEPOINT '"
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            r2.append(r1)     // Catch: java.lang.Throwable -> L7b
            r3 = 39
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7b
            fa.a.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
        Lae:
            kotlin.collections.m<w9.l$c> r6 = r0.transactionStack     // Catch: java.lang.Throwable -> L7b
            w9.l$c r0 = new w9.l$c     // Catch: java.lang.Throwable -> L7b
            r2 = 0
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L7b
            r6.addLast(r0)     // Catch: java.lang.Throwable -> L7b
            l30.j0 r6 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L7b
            r7.k(r4)
            return r6
        Lbf:
            r7.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w9.l.i(u9.d0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(boolean r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w9.l.j(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m() {
        return this._isRecycled.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(2:22|23)(1:(2:15|16)(4:17|78|18|68)))(6:24|80|25|(1:42)|43|(1:63)(1:46)))(1:29))(5:30|(1:32)|33|(1:36)|63)|76|37|(4:40|(0)|43|(0))|63|(2:(1:71)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a4, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
    
        r13 = r12;
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
    
        r12 = r12.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
    
        r0.f83539a = r12;
        r0.f83540b = null;
        r0.f83544f = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r13.j(false, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c2, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c3, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c4, code lost:
    
        r9 = r12;
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
    
        if (r13.j(false, r0) != r1) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #1 {all -> 0x00c0, blocks: (B:49:0x00a8, B:51:0x00ac), top: B:72:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> java.lang.Object o(u9.d0.a r12, z30.p<? super u9.c0<R>, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super R> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w9.l.o(u9.d0$a, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u9.d0
    public <R> Object a(d0.a aVar, p<? super c0<R>, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        if (m()) {
            fa.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        w9.a aVar2 = (w9.a) continuation.getContext().get(w9.a.INSTANCE);
        if (aVar2 != null && aVar2.getConnectionWrapper() == this) {
            return o(aVar, pVar, continuation);
        }
        fa.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // u9.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object b(java.lang.String r7, z30.l<? super fa.d, ? extends R> r8, kotlin.coroutines.Continuation<? super R> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof w9.l.h
            if (r0 == 0) goto L13
            r0 = r9
            w9.l$h r0 = (w9.l.h) r0
            int r1 = r0.f83551g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f83551g = r1
            goto L18
        L13:
            w9.l$h r0 = new w9.l$h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f83549e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f83551g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r7 = r0.f83548d
            o70.a r7 = (o70.a) r7
            java.lang.Object r8 = r0.f83547c
            z30.l r8 = (z30.l) r8
            java.lang.Object r1 = r0.f83546b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f83545a
            w9.l r0 = (w9.l) r0
            l30.v.b(r9)
            r9 = r7
            r7 = r1
            goto L77
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            l30.v.b(r9)
            boolean r9 = g(r6)
            r2 = 21
            if (r9 != 0) goto La5
            p30.h r9 = r0.getContext()
            w9.a$a r5 = w9.a.INSTANCE
            p30.h$b r9 = r9.get(r5)
            w9.a r9 = (w9.a) r9
            if (r9 == 0) goto L9a
            w9.l r9 = r9.getConnectionWrapper()
            if (r9 != r6) goto L9a
            w9.i r9 = r6.delegate
            r0.f83545a = r6
            r0.f83546b = r7
            r0.f83547c = r8
            r0.f83548d = r9
            r0.f83551g = r3
            java.lang.Object r0 = r9.g(r4, r0)
            if (r0 != r1) goto L76
            return r1
        L76:
            r0 = r6
        L77:
            w9.l$a r1 = new w9.l$a     // Catch: java.lang.Throwable -> L8d
            w9.i r2 = r0.delegate     // Catch: java.lang.Throwable -> L8d
            fa.d r7 = r2.P1(r7)     // Catch: java.lang.Throwable -> L8d
            r1.<init>(r0, r7)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r7 = r8.invoke(r1)     // Catch: java.lang.Throwable -> L8f
            x30.a.a(r1, r4)     // Catch: java.lang.Throwable -> L8d
            r9.k(r4)
            return r7
        L8d:
            r7 = move-exception
            goto L96
        L8f:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r8 = move-exception
            x30.a.a(r1, r7)     // Catch: java.lang.Throwable -> L8d
            throw r8     // Catch: java.lang.Throwable -> L8d
        L96:
            r9.k(r4)
            throw r7
        L9a:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            fa.a.b(r2, r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        La5:
            java.lang.String r7 = "Connection is recycled"
            fa.a.b(r2, r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w9.l.b(java.lang.String, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u9.d0
    public Object c(Continuation<? super Boolean> continuation) {
        if (m()) {
            fa.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        w9.a aVar = (w9.a) continuation.getContext().get(w9.a.INSTANCE);
        if (aVar != null && aVar.getConnectionWrapper() == this) {
            return kotlin.coroutines.jvm.internal.b.a(!this.transactionStack.isEmpty());
        }
        fa.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // w9.m
    public fa.b d() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final i getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public final void n() throws Exception {
        if (this._isRecycled.compareAndSet(false, true)) {
            try {
                fa.a.a(this.delegate, "ROLLBACK TRANSACTION");
            } catch (SQLException unused) {
            }
        }
    }
}
