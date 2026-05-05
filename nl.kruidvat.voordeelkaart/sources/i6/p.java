package i6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.SolidColor;
import v4.a4;
import v4.j1;
import v4.r1;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b`\u0018\u0000 \u00112\u00020\u0001:\u0002\u0014\u0011J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Li6/p;", "", "other", "j", "(Li6/p;)Li6/p;", "Lkotlin/Function0;", "e", "(Lz30/a;)Li6/p;", "Lv4/r1;", "d", "()J", "color", "Lv4/j1;", "k", "()Lv4/j1;", "brush", "", "a", "()F", "alpha", "b", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f36685a;

    /* JADX INFO: renamed from: i6.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextForegroundStyle.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Li6/p$a;", "", "<init>", "()V", "Lv4/r1;", "color", "Li6/p;", "b", "(J)Li6/p;", "Lv4/j1;", "brush", "", "alpha", "a", "(Lv4/j1;F)Li6/p;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f36685a = new Companion();

        private Companion() {
        }

        public final p a(j1 brush, float alpha) {
            if (brush == null) {
                return b.f36686b;
            }
            if (brush instanceof SolidColor) {
                return b(m.c(((SolidColor) brush).getValue(), alpha));
            }
            if (brush instanceof a4) {
                return new BrushStyle((a4) brush, alpha);
            }
            throw new NoWhenBranchMatchedException();
        }

        public final p b(long color) {
            return color != 16 ? new ColorStyle(color, null) : b.f36686b;
        }
    }

    /* JADX INFO: compiled from: TextForegroundStyle.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Li6/p$b;", "Li6/p;", "<init>", "()V", "Lv4/r1;", "d", "()J", "color", "Lv4/j1;", "k", "()Lv4/j1;", "brush", "", "a", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f36686b = new b();

        private b() {
        }

        @Override // i6.p
        /* JADX INFO: renamed from: a */
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // i6.p
        /* JADX INFO: renamed from: d */
        public long getValue() {
            return r1.INSTANCE.h();
        }

        @Override // i6.p
        public j1 k() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static float i(p pVar) {
        return ((BrushStyle) pVar).getAlpha();
    }

    /* JADX INFO: renamed from: a */
    float getAlpha();

    /* JADX INFO: renamed from: d */
    long getValue();

    default p e(z30.a<? extends p> other) {
        return !kotlin.jvm.internal.s.e(this, b.f36686b) ? this : other.invoke();
    }

    default p j(p other) {
        boolean z11 = other instanceof BrushStyle;
        if (!z11 || !(this instanceof BrushStyle)) {
            return (!z11 || (this instanceof BrushStyle)) ? (z11 || !(this instanceof BrushStyle)) ? other.e(new z30.a() { // from class: i6.o
                @Override // z30.a
                public final Object invoke() {
                    return p.h(this.f36683a);
                }
            }) : this : other;
        }
        BrushStyle cVar = (BrushStyle) other;
        return new BrushStyle(cVar.getValue(), m.d(cVar.getAlpha(), new z30.a() { // from class: i6.n
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(p.i(this.f36682a));
            }
        }));
    }

    j1 k();

    /* JADX INFO: Access modifiers changed from: private */
    static p h(p pVar) {
        return pVar;
    }
}
