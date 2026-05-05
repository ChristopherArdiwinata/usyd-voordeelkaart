package r2;

import com.adyen.threeds2.R;
import i70.a0;
import i70.h0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: InteractionSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lr2/n;", "Lr2/m;", "<init>", "()V", "Lr2/j;", "interaction", "Ll30/j0;", "a", "(Lr2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lr2/j;)Z", "Li70/a0;", "Li70/a0;", "d", "()Li70/a0;", "interactions", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a0<j> interactions = h0.b(0, 16, h70.a.DROP_OLDEST, 1, null);

    @Override // r2.m
    public Object a(j jVar, Continuation<? super j0> continuation) {
        Object objEmit = c().emit(jVar, continuation);
        return objEmit == q30.b.f() ? objEmit : j0.f45804a;
    }

    @Override // r2.m
    public boolean b(j interaction) {
        return c().a(interaction);
    }

    @Override // r2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a0<j> c() {
        return this.interactions;
    }
}
