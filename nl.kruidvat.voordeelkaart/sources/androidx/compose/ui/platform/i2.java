package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.C3835g3;
import kotlin.InterfaceC3827f2;
import kotlin.Metadata;
import o4.n;
import p30.h;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\u0006\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/i2;", "Lo4/n;", "<init>", "()V", "", "<set-?>", "a", "Lz3/f2;", "b0", "()F", "(F)V", "scaleFactor", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class i2 implements o4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 scaleFactor = C3835g3.a(1.0f);

    public void a(float f11) {
        this.scaleFactor.J(f11);
    }

    @Override // o4.n
    public float b0() {
        return this.scaleFactor.a();
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) n.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) n.a.b(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h minusKey(h.c<?> cVar) {
        return n.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h plus(p30.h hVar) {
        return n.a.d(this, hVar);
    }
}
