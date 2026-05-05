package kotlin;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import f5.a;
import f5.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import z30.l;

/* JADX INFO: renamed from: c3.d3, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/Function1;", "Lf5/b;", "", "shortcutModifier", "Lc3/c3;", "a", "(Lz30/l;)Lc3/c3;", "Lc3/c3;", "b", "()Lc3/c3;", "defaultKeyMapping", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c3 f11627a = new c(a(new f0() { // from class: c3.d3.b
        @Override // kotlin.jvm.internal.f0, g40.n
        public Object get(Object obj) {
            return Boolean.valueOf(d.e(((f5.b) obj).getNativeKeyEvent()));
        }
    }));

    /* JADX INFO: renamed from: c3.d3$a */
    /* JADX INFO: compiled from: KeyMapping.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"c3/d3$a", "Lc3/c3;", "Lf5/b;", "event", "Lc3/a3;", "a", "(Landroid/view/KeyEvent;)Lc3/a3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements c3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<f5.b, Boolean> f11628a;

        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super f5.b, Boolean> lVar) {
            this.f11628a = lVar;
        }

        @Override // kotlin.c3
        public a3 a(KeyEvent event) {
            if (this.f11628a.invoke(f5.b.a(event)).booleanValue() && d.f(event)) {
                if (f5.a.G(d.a(event), f5.a.INSTANCE.E())) {
                    return a3.REDO;
                }
                return null;
            }
            if (this.f11628a.invoke(f5.b.a(event)).booleanValue()) {
                long jA = d.a(event);
                a.Companion companion = f5.a.INSTANCE;
                if (f5.a.G(jA, companion.e()) || f5.a.G(jA, companion.q())) {
                    return a3.COPY;
                }
                if (f5.a.G(jA, companion.B())) {
                    return a3.PASTE;
                }
                if (f5.a.G(jA, companion.C())) {
                    return a3.CUT;
                }
                if (f5.a.G(jA, companion.a())) {
                    return a3.SELECT_ALL;
                }
                if (f5.a.G(jA, companion.D())) {
                    return a3.REDO;
                }
                if (f5.a.G(jA, companion.E())) {
                    return a3.UNDO;
                }
                return null;
            }
            if (d.e(event)) {
                return null;
            }
            if (d.f(event)) {
                long jA2 = d.a(event);
                a.Companion companion2 = f5.a.INSTANCE;
                if (f5.a.G(jA2, companion2.k())) {
                    return a3.SELECT_LEFT_CHAR;
                }
                if (f5.a.G(jA2, companion2.l())) {
                    return a3.SELECT_RIGHT_CHAR;
                }
                if (f5.a.G(jA2, companion2.m())) {
                    return a3.SELECT_UP;
                }
                if (f5.a.G(jA2, companion2.j())) {
                    return a3.SELECT_DOWN;
                }
                if (f5.a.G(jA2, companion2.x())) {
                    return a3.SELECT_PAGE_UP;
                }
                if (f5.a.G(jA2, companion2.w())) {
                    return a3.SELECT_PAGE_DOWN;
                }
                if (f5.a.G(jA2, companion2.s())) {
                    return a3.SELECT_LINE_START;
                }
                if (f5.a.G(jA2, companion2.r())) {
                    return a3.SELECT_LINE_END;
                }
                if (f5.a.G(jA2, companion2.q())) {
                    return a3.PASTE;
                }
                return null;
            }
            long jA3 = d.a(event);
            a.Companion companion3 = f5.a.INSTANCE;
            if (f5.a.G(jA3, companion3.k())) {
                return a3.LEFT_CHAR;
            }
            if (f5.a.G(jA3, companion3.l())) {
                return a3.RIGHT_CHAR;
            }
            if (f5.a.G(jA3, companion3.m())) {
                return a3.UP;
            }
            if (f5.a.G(jA3, companion3.j())) {
                return a3.DOWN;
            }
            if (f5.a.G(jA3, companion3.i())) {
                return a3.CENTER;
            }
            if (f5.a.G(jA3, companion3.x())) {
                return a3.PAGE_UP;
            }
            if (f5.a.G(jA3, companion3.w())) {
                return a3.PAGE_DOWN;
            }
            if (f5.a.G(jA3, companion3.s())) {
                return a3.LINE_START;
            }
            if (f5.a.G(jA3, companion3.r())) {
                return a3.LINE_END;
            }
            if (f5.a.G(jA3, companion3.n()) || f5.a.G(jA3, companion3.v())) {
                return a3.NEW_LINE;
            }
            if (f5.a.G(jA3, companion3.d())) {
                return a3.DELETE_PREV_CHAR;
            }
            if (f5.a.G(jA3, companion3.h())) {
                return a3.DELETE_NEXT_CHAR;
            }
            if (f5.a.G(jA3, companion3.y())) {
                return a3.PASTE;
            }
            if (f5.a.G(jA3, companion3.g())) {
                return a3.CUT;
            }
            if (f5.a.G(jA3, companion3.f())) {
                return a3.COPY;
            }
            if (f5.a.G(jA3, companion3.A())) {
                return a3.TAB;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c3.d3$c */
    /* JADX INFO: compiled from: KeyMapping.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"c3/d3$c", "Lc3/c3;", "Lf5/b;", "event", "Lc3/a3;", "a", "(Landroid/view/KeyEvent;)Lc3/a3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements c3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c3 f11630a;

        c(c3 c3Var) {
            this.f11630a = c3Var;
        }

        @Override // kotlin.c3
        public a3 a(KeyEvent event) {
            a3 a3Var = null;
            if (d.f(event) && d.e(event)) {
                long jA = d.a(event);
                a.Companion companion = f5.a.INSTANCE;
                if (f5.a.G(jA, companion.k())) {
                    a3Var = a3.SELECT_LEFT_WORD;
                } else if (f5.a.G(jA, companion.l())) {
                    a3Var = a3.SELECT_RIGHT_WORD;
                } else if (f5.a.G(jA, companion.m())) {
                    a3Var = a3.SELECT_PREV_PARAGRAPH;
                } else if (f5.a.G(jA, companion.j())) {
                    a3Var = a3.SELECT_NEXT_PARAGRAPH;
                }
            } else if (d.e(event)) {
                long jA2 = d.a(event);
                a.Companion companion2 = f5.a.INSTANCE;
                if (f5.a.G(jA2, companion2.k())) {
                    a3Var = a3.LEFT_WORD;
                } else if (f5.a.G(jA2, companion2.l())) {
                    a3Var = a3.RIGHT_WORD;
                } else if (f5.a.G(jA2, companion2.m())) {
                    a3Var = a3.PREV_PARAGRAPH;
                } else if (f5.a.G(jA2, companion2.j())) {
                    a3Var = a3.NEXT_PARAGRAPH;
                } else if (f5.a.G(jA2, companion2.p())) {
                    a3Var = a3.DELETE_PREV_CHAR;
                } else if (f5.a.G(jA2, companion2.h())) {
                    a3Var = a3.DELETE_NEXT_WORD;
                } else if (f5.a.G(jA2, companion2.d())) {
                    a3Var = a3.DELETE_PREV_WORD;
                } else if (f5.a.G(jA2, companion2.c())) {
                    a3Var = a3.DESELECT;
                }
            } else if (d.f(event)) {
                long jA3 = d.a(event);
                a.Companion companion3 = f5.a.INSTANCE;
                if (f5.a.G(jA3, companion3.s())) {
                    a3Var = a3.SELECT_LINE_START;
                } else if (f5.a.G(jA3, companion3.r())) {
                    a3Var = a3.SELECT_LINE_END;
                }
            } else if (d.d(event)) {
                long jA4 = d.a(event);
                a.Companion companion4 = f5.a.INSTANCE;
                if (f5.a.G(jA4, companion4.d())) {
                    a3Var = a3.DELETE_FROM_LINE_START;
                } else if (f5.a.G(jA4, companion4.h())) {
                    a3Var = a3.DELETE_TO_LINE_END;
                }
            }
            return a3Var == null ? this.f11630a.a(event) : a3Var;
        }
    }

    public static final c3 a(l<? super f5.b, Boolean> lVar) {
        return new a(lVar);
    }

    public static final c3 b() {
        return f11627a;
    }
}
