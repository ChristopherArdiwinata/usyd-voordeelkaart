package kotlin;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: renamed from: x2.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lo4/m;", "Lx2/v;", "state", "Lx2/q;", "beyondBoundsInfo", "", "reverseLayout", "Lp2/y1;", "orientation", "b", "(Lo4/m;Lx2/v;Lx2/q;ZLp2/y1;)Lo4/m;", "", "c", "()Ljava/lang/Void;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3690s {
    public static final m b(m mVar, InterfaceC3702v interfaceC3702v, C3682q c3682q, boolean z11, EnumC2622y1 enumC2622y1) {
        return mVar.x(new C3686r(interfaceC3702v, c3682q, z11, enumC2622y1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}
