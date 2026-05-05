package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o4.m;
import z30.a;
import z30.p;

/* JADX INFO: renamed from: v3.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B9\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, d2 = {"Lv3/i0;", "", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lo4/m;", "modifier", "Landroidx/compose/ui/window/m;", "properties", "content", "<init>", "(Lz30/a;Lo4/m;Landroidx/compose/ui/window/m;Lz30/p;)V", "a", "Lz30/a;", "c", "()Lz30/a;", "b", "Lo4/m;", "()Lo4/m;", "Landroidx/compose/ui/window/m;", "d", "()Landroidx/compose/ui/window/m;", "Lz30/p;", "()Lz30/p;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3336i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<j0> onDismissRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m modifier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.window.m properties;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC3901q, Integer, j0> content;

    /* JADX WARN: Multi-variable type inference failed */
    public C3336i0(a<j0> aVar, m mVar, androidx.compose.ui.window.m mVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
        this.onDismissRequest = aVar;
        this.modifier = mVar;
        this.properties = mVar2;
        this.content = pVar;
    }

    public final p<InterfaceC3901q, Integer, j0> a() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m getModifier() {
        return this.modifier;
    }

    public final a<j0> c() {
        return this.onDismissRequest;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final androidx.compose.ui.window.m getProperties() {
        return this.properties;
    }
}
