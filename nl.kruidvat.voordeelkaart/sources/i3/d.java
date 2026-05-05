package i3;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: TextContextMenuModifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tR4\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Li3/d;", "Ln5/m;", "Ln5/h;", "Lkotlin/Function2;", "Le3/a;", "Landroid/content/Context;", "Ll30/j0;", "builder", "<init>", "(Lz30/p;)V", "r", "Lz30/p;", "getBuilder", "()Lz30/p;", "h3", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d extends n5.m implements n5.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super e3.a, ? super Context, j0> builder;

    public d(z30.p<? super e3.a, ? super Context, j0> pVar) {
        this.builder = pVar;
        Z2(new a(new z30.l() { // from class: i3.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d.g3(this.f36511a, (e3.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g3(d dVar, e3.a aVar) {
        dVar.builder.invoke(aVar, n5.i.a(dVar, AndroidCompositionLocals_androidKt.d()));
        return j0.f45804a;
    }

    public final void h3(z30.p<? super e3.a, ? super Context, j0> pVar) {
        this.builder = pVar;
    }
}
