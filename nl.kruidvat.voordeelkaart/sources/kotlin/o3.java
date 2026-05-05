package kotlin;

import com.adyen.threeds2.R;
import f2.q0;
import i70.h;
import kotlin.C3941v4;
import kotlin.InterfaceC3834g2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import q30.b;
import r2.e;
import r2.f;
import r2.i;
import r2.j;
import r2.k;
import r2.o;

/* JADX INFO: compiled from: LinkStateInteractionSourceObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lc3/o3;", "", "Lr2/k;", "interactionSource", "<init>", "(Lr2/k;)V", "Ll30/j0;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lr2/k;", "", "b", "I", "Focused", "c", "Hovered", "d", "Pressed", "Lz3/g2;", "Lz3/g2;", "interactionState", "", "f", "()Z", "isFocused", "g", "isHovered", "h", "isPressed", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int Focused = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int Hovered = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int Pressed = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 interactionState = C3941v4.a(0);

    /* JADX INFO: compiled from: LinkStateInteractionSourceObserver.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T> implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0<j> f11911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o3 f11912b;

        a(q0<j> q0Var, o3 o3Var) {
            this.f11911a = q0Var;
            this.f11912b = o3Var;
        }

        @Override // i70.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(j jVar, Continuation<? super j0> continuation) {
            int i11;
            if ((jVar instanceof r2.h) || (jVar instanceof e) || (jVar instanceof o.b)) {
                this.f11911a.n(jVar);
            } else if (jVar instanceof i) {
                this.f11911a.z(((i) jVar).getEnter());
            } else if (jVar instanceof f) {
                this.f11911a.z(((f) jVar).getFocus());
            } else if (jVar instanceof o.c) {
                this.f11911a.z(((o.c) jVar).getPress());
            } else if (jVar instanceof o.a) {
                this.f11911a.z(((o.a) jVar).getPress());
            }
            q0<j> q0Var = this.f11911a;
            o3 o3Var = this.f11912b;
            Object[] objArr = q0Var.content;
            int i12 = q0Var._size;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                j jVar2 = (j) objArr[i14];
                if (jVar2 instanceof r2.h) {
                    i11 = o3Var.Hovered;
                } else if (jVar2 instanceof e) {
                    i11 = o3Var.Focused;
                } else if (jVar2 instanceof o.b) {
                    i11 = o3Var.Pressed;
                }
                i13 |= i11;
            }
            this.f11912b.interactionState.k(i13);
            return j0.f45804a;
        }
    }

    public o3(k kVar) {
        this.interactionSource = kVar;
    }

    public final Object e(Continuation<? super j0> continuation) {
        Object objCollect = this.interactionSource.c().collect(new a(new q0(0, 1, null), this), continuation);
        return objCollect == b.f() ? objCollect : j0.f45804a;
    }

    public final boolean f() {
        return (this.interactionState.g() & this.Focused) != 0;
    }

    public final boolean g() {
        return (this.interactionState.g() & this.Hovered) != 0;
    }

    public final boolean h() {
        return (this.interactionState.g() & this.Pressed) != 0;
    }
}
