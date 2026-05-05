package i3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import n5.i2;
import o4.m;

/* JADX INFO: compiled from: TextContextMenuModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Li3/a;", "Lo4/m$c;", "Ln5/i2;", "Lkotlin/Function1;", "Le3/a;", "Ll30/j0;", "builder", "<init>", "(Lz30/l;)V", "p", "Lz30/l;", "Z2", "()Lz30/l;", "setBuilder", "", "U", "()Ljava/lang/Object;", "traverseKey", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends m.c implements i2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super e3.a, j0> builder;

    public a(z30.l<? super e3.a, j0> lVar) {
        this.builder = lVar;
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U */
    public Object getTraverseKey() {
        return f.f36513a;
    }

    public final z30.l<e3.a, j0> Z2() {
        return this.builder;
    }
}
