package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import n5.v;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: l5.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnGloballyPositionedModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Ll5/h1;", "Lo4/m$c;", "Ln5/v;", "Lkotlin/Function1;", "Ll5/a0;", "Ll30/j0;", "callback", "<init>", "(Lz30/l;)V", "coordinates", "s", "(Ll5/a0;)V", "p", "Lz30/l;", "getCallback", "()Lz30/l;", "Z2", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2400h1 extends m.c implements v {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private l<? super InterfaceC2371a0, j0> callback;

    public C2400h1(l<? super InterfaceC2371a0, j0> lVar) {
        this.callback = lVar;
    }

    public final void Z2(l<? super InterfaceC2371a0, j0> lVar) {
        this.callback = lVar;
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        this.callback.invoke(coordinates);
    }
}
