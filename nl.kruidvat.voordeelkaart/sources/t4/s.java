package t4;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import j5.RotaryScrollEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H&¢\u0006\u0004\b\u001c\u0010\u0014J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010 J'\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$H&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$H&¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0012H&¢\u0006\u0004\b1\u0010\u0014J\u000f\u00102\u001a\u00020\u0012H&¢\u0006\u0004\b2\u0010\u0014J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u000bH&¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00122\u0006\u00103\u001a\u000206H&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0012H&¢\u0006\u0004\b9\u0010\u0014R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001e\u0010J\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u00105R\u001c\u0010N\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010 \"\u0004\bL\u0010Mø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006OÀ\u0006\u0001"}, d2 = {"Lt4/s;", "Lt4/o;", "Lt4/g;", "focusDirection", "Lu4/g;", "previouslyFocusedRect", "", "a", "(Lt4/g;Lu4/g;)Z", "focusedRect", "Lkotlin/Function1;", "Lt4/o0;", "onFound", "y", "(ILu4/g;Lz30/l;)Ljava/lang/Boolean;", "wrapAroundForOneDimensionalFocus", "g", "(IZ)Z", "Ll30/j0;", "z", "()V", "force", "refreshFocusEvents", "clearOwnerFocus", "t", "(ZZZI)Z", "w", "(I)Z", "c", "e", "()Lu4/g;", "v", "()Z", "s", "Lf5/b;", "keyEvent", "Lkotlin/Function0;", "onFocusedItem", "p", "(Landroid/view/KeyEvent;Lz30/a;)Z", "l", "(Landroid/view/KeyEvent;)Z", "Lj5/b;", "event", "h", "(Lj5/b;Lz30/a;)Z", "Le5/c;", "B", "(Le5/c;)Z", "q", "b", "node", "n", "(Lt4/o0;)V", "Lt4/j;", "i", "(Lt4/j;)V", "o", "Lo4/m;", "d", "()Lo4/m;", "modifier", "Lf2/q0;", "Lt4/n;", "f", "()Lf2/q0;", "listeners", "Lt4/k0;", "u", "()Lt4/k0;", "rootState", "m", "()Lt4/o0;", "x", "activeFocusTargetNode", "r", "setFocusCaptured", "(Z)V", "isFocusCaptured", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface s extends o {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: FocusOwner.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f70977b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean k(s sVar, KeyEvent keyEvent, z30.a aVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i11 & 2) != 0) {
            aVar = a.f70977b;
        }
        return sVar.p(keyEvent, aVar);
    }

    boolean B(e5.c event);

    boolean a(g focusDirection, u4.g previouslyFocusedRect);

    void b();

    void c();

    o4.m d();

    u4.g e();

    f2.q0<n> f();

    boolean g(int focusDirection, boolean wrapAroundForOneDimensionalFocus);

    boolean h(RotaryScrollEvent event, z30.a<Boolean> onFocusedItem);

    void i(j node);

    boolean l(KeyEvent keyEvent);

    o0 m();

    void n(o0 node);

    void o();

    boolean p(KeyEvent keyEvent, z30.a<Boolean> onFocusedItem);

    void q();

    boolean r();

    boolean s();

    boolean t(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection);

    k0 u();

    boolean v();

    boolean w(int focusDirection);

    void x(o0 o0Var);

    Boolean y(int focusDirection, u4.g focusedRect, z30.l<? super o0, Boolean> onFound);

    void z();
}
