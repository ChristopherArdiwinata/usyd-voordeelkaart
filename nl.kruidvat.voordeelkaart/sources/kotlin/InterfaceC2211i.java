package kotlin;

import com.adyen.threeds2.R;
import i2.c4;
import i2.g2;
import i2.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l6.o;
import z30.l;

/* JADX INFO: renamed from: h2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0010J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0001\u0001\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lh2/i;", m20.a.f49005b, "Li2/g2$b;", "Lh2/i$a;", "towards", "Li2/h0;", "Ll6/o;", "animationSpec", "Lkotlin/Function1;", "", "initialOffset", "Lh2/c0;", "b", "(ILi2/h0;Lz30/l;)Lh2/c0;", "targetOffset", "Lh2/e0;", "a", "(ILi2/h0;Lz30/l;)Lh2/e0;", "Lh2/j;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2211i<S> extends g2.b<S> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.i$b */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class b extends u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f33801b = new b();

        b() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.i$c */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class c extends u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f33802b = new c();

        c() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ AbstractC2200e0 d(InterfaceC2211i interfaceC2211i, int i11, h0 h0Var, l lVar, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideOutOfContainer-mOhB8PU");
        }
        if ((i12 & 2) != 0) {
            h0Var = i2.l.j(0.0f, 0.0f, o.c(c4.c(o.INSTANCE)), 3, null);
        }
        if ((i12 & 4) != 0) {
            lVar = c.f33802b;
        }
        return interfaceC2211i.a(i11, h0Var, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ AbstractC2194c0 f(InterfaceC2211i interfaceC2211i, int i11, h0 h0Var, l lVar, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideIntoContainer-mOhB8PU");
        }
        if ((i12 & 2) != 0) {
            h0Var = i2.l.j(0.0f, 0.0f, o.c(c4.c(o.INSTANCE)), 3, null);
        }
        if ((i12 & 4) != 0) {
            lVar = b.f33801b;
        }
        return interfaceC2211i.b(i11, h0Var, lVar);
    }

    AbstractC2200e0 a(int towards, h0<o> animationSpec, l<? super Integer, Integer> targetOffset);

    AbstractC2194c0 b(int towards, h0<o> animationSpec, l<? super Integer, Integer> initialOffset);

    /* JADX INFO: renamed from: h2.i$a */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0007"}, d2 = {"Lh2/i$a;", "", "", "value", "g", "(I)I", "a", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f33795b = g(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f33796c = g(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f33797d = g(2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f33798e = g(3);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f33799f = g(4);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f33800g = g(5);

        /* JADX INFO: renamed from: h2.i$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lh2/i$a$a;", "", "<init>", "()V", "Lh2/i$a;", "Left", "I", "c", "()I", "Right", "d", "Up", "f", "Down", "a", "Start", "e", "End", "b", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return a.f33798e;
            }

            public final int b() {
                return a.f33800g;
            }

            public final int c() {
                return a.f33795b;
            }

            public final int d() {
                return a.f33796c;
            }

            public final int e() {
                return a.f33799f;
            }

            public final int f() {
                return a.f33797d;
            }

            private Companion() {
            }
        }

        public static final boolean h(int i11, int i12) {
            return i11 == i12;
        }

        public static int g(int i11) {
            return i11;
        }
    }
}
