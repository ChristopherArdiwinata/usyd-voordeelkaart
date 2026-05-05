package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C2429o2;
import kotlin.C2434q;
import kotlin.C3881n0;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import l6.i;
import o4.m;

/* JADX INFO: renamed from: v3.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Lo4/m;", "h", "(Lo4/m;)Lo4/m;", "Ll5/q;", "a", "Ll5/q;", "g", "()Ll5/q;", "MinimumInteractiveTopAlignmentLine", "Ll5/o2;", "b", "Ll5/o2;", "f", "()Ll5/o2;", "MinimumInteractiveLeftAlignmentLine", "Lz3/l3;", "", "c", "Lz3/l3;", "getLocalMinimumInteractiveComponentEnforcement", "()Lz3/l3;", "getLocalMinimumInteractiveComponentEnforcement$annotations", "()V", "LocalMinimumInteractiveComponentEnforcement", "Ll6/i;", "d", "e", "LocalMinimumInteractiveComponentSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3279e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2434q f77757a = new C2434q(b.f77762b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2429o2 f77758b = new C2429o2(a.f77761b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC3870l3<Boolean> f77759c = C3881n0.j(new z30.a() { // from class: v3.c3
        @Override // z30.a
        public final Object invoke() {
            return Boolean.valueOf(C3279e3.c());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC3870l3<i> f77760d = C3881n0.j(new z30.a() { // from class: v3.d3
        @Override // z30.a
        public final Object invoke() {
            return C3279e3.d();
        }
    });

    /* JADX INFO: renamed from: v3.e3$a */
    /* JADX INFO: compiled from: InteractiveComponentSize.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements z30.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f77761b = new a();

        a() {
            super(2, b40.a.class, "min", "min(II)I", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m(num.intValue(), num2.intValue());
        }

        public final Integer m(int i11, int i12) {
            return Integer.valueOf(Math.min(i11, i12));
        }
    }

    /* JADX INFO: renamed from: v3.e3$b */
    /* JADX INFO: compiled from: InteractiveComponentSize.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends p implements z30.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f77762b = new b();

        b() {
            super(2, b40.a.class, "min", "min(II)I", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m(num.intValue(), num2.intValue());
        }

        public final Integer m(int i11, int i12) {
            return Integer.valueOf(Math.min(i11, i12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i d() {
        return i.d(i.j(48));
    }

    public static final AbstractC3870l3<i> e() {
        return f77760d;
    }

    public static final C2429o2 f() {
        return f77758b;
    }

    public static final C2434q g() {
        return f77757a;
    }

    public static final m h(m mVar) {
        return mVar.x(C3444p3.f78967d);
    }
}
