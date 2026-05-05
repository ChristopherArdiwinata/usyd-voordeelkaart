package r60;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f64732c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f64733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64734b;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class b extends kotlin.collections.c<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f64735c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d<T> f64736d;

        b(d<T> dVar) {
            this.f64736d = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.c
        protected void b() {
            do {
                int i11 = this.f64735c + 1;
                this.f64735c = i11;
                if (i11 >= ((d) this.f64736d).f64733a.length) {
                    break;
                }
            } while (((d) this.f64736d).f64733a[this.f64735c] == null);
            if (this.f64735c >= ((d) this.f64736d).f64733a.length) {
                c();
                return;
            }
            Object obj = ((d) this.f64736d).f64733a[this.f64735c];
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            d(obj);
        }
    }

    private d(Object[] objArr, int i11) {
        super(null);
        this.f64733a = objArr;
        this.f64734b = i11;
    }

    private final void f(int i11) {
        Object[] objArr = this.f64733a;
        if (objArr.length > i11) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i11);
        Object[] objArrCopyOf = Arrays.copyOf(this.f64733a, length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        this.f64733a = objArrCopyOf;
    }

    @Override // r60.c
    public int b() {
        return this.f64734b;
    }

    @Override // r60.c
    public void c(int i11, T value) {
        kotlin.jvm.internal.s.i(value, "value");
        f(i11);
        if (this.f64733a[i11] == null) {
            this.f64734b = b() + 1;
        }
        this.f64733a[i11] = value;
    }

    @Override // r60.c
    public T get(int i11) {
        return (T) kotlin.collections.n.t0(this.f64733a, i11);
    }

    @Override // r60.c, java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this);
    }

    public d() {
        this(new Object[20], 0);
    }
}
