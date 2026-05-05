package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0012\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Li2/x0;", "T", "Li2/d0;", "Li2/x0$b;", "config", "<init>", "(Li2/x0$b;)V", "Li2/s;", "V", "Li2/u2;", "converter", "Li2/y3;", "f", "(Li2/u2;)Li2/y3;", "a", "Li2/x0$b;", "getConfig", "()Li2/x0$b;", "b", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0<T> implements d0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b<T> config;

    /* JADX INFO: compiled from: AnimationSpec.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Li2/x0$a;", "T", "Li2/w0;", "value", "Li2/e0;", "easing", "Li2/v;", "arcMode", "<init>", "(Ljava/lang/Object;Li2/e0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "I", "d", "setArcMode-Rur9ykg$animation_core", "(I)V", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> extends w0<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int arcMode;

        public /* synthetic */ a(Object obj, e0 e0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, e0Var, i11);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getArcMode() {
            return this.arcMode;
        }

        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return kotlin.jvm.internal.s.e(aVar.b(), b()) && kotlin.jvm.internal.s.e(aVar.getEasing(), getEasing()) && v.c(aVar.arcMode, this.arcMode);
        }

        public int hashCode() {
            T tB = b();
            return ((((tB != null ? tB.hashCode() : 0) * 31) + v.d(this.arcMode)) * 31) + getEasing().hashCode();
        }

        private a(T t11, e0 e0Var, int i11) {
            super(t11, e0Var, null);
            this.arcMode = i11;
        }

        public /* synthetic */ a(Object obj, e0 e0Var, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i12 & 2) != 0 ? g0.e() : e0Var, (i12 & 4) != 0 ? v.INSTANCE.a() : i11, null);
        }
    }

    /* JADX INFO: compiled from: AnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0096\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Li2/x0$b;", "T", "Li2/y0;", "Li2/x0$a;", "<init>", "()V", "", "timeStamp", "f", "(Ljava/lang/Object;I)Li2/x0$a;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> extends y0<T, a<T>> {
        public b() {
            super(null);
        }

        public a<T> f(T t11, int i11) {
            a<T> aVar = new a<>(t11, null, 0, 6, null);
            c().r(i11, aVar);
            return aVar;
        }
    }

    public x0(b<T> bVar) {
        this.config = bVar;
    }

    @Override // i2.h0, i2.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public <V extends s> y3<V> a(u2<T, V> converter) {
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i11;
        f2.i0 i0Var = new f2.i0(this.config.c().get_size() + 2);
        f2.j0 j0Var = new f2.j0(this.config.c().get_size());
        f2.j0<a<T>> j0VarC = this.config.c();
        int[] iArr3 = j0VarC.keys;
        Object[] objArr = j0VarC.values;
        long[] jArr3 = j0VarC.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j11 = jArr3[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((255 & j11) < 128) {
                            int i16 = (i12 << 3) + i15;
                            int i17 = iArr3[i16];
                            a aVar = (a) objArr[i16];
                            i0Var.k(i17);
                            i11 = i13;
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            j0Var.r(i17, new VectorizedKeyframeSpecElementInfo(converter.a().invoke(aVar.b()), aVar.getEasing(), aVar.getArcMode(), null));
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            i11 = i13;
                        }
                        j11 >>= i11;
                        i15++;
                        i13 = i11;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    if (i14 != i13) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        }
        if (!this.config.c().a(0)) {
            i0Var.j(0, 0);
        }
        if (!this.config.c().a(this.config.getDurationMillis())) {
            i0Var.k(this.config.getDurationMillis());
        }
        i0Var.s();
        return new y3<>(i0Var, j0Var, this.config.getDurationMillis(), this.config.getDelayMillis(), g0.e(), v.INSTANCE.a(), null);
    }
}
