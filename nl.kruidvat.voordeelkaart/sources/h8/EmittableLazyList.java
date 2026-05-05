package h8;

import android.os.Bundle;
import com.adyen.threeds2.R;
import d8.p;
import d8.t;
import kotlin.Metadata;
import m8.Alignment;

/* JADX INFO: renamed from: h8.b, reason: from toString */
/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lh8/b;", "Ld8/p;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "d", "Ld8/t;", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "Lm8/a$b;", "I", "i", "()I", "k", "(I)V", "horizontalAlignment", "Landroid/os/Bundle;", "f", "Landroid/os/Bundle;", "h", "()Landroid/os/Bundle;", "j", "(Landroid/os/Bundle;)V", "activityOptions", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class EmittableLazyList extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t modifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private int horizontalAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private Bundle activityOptions;

    public EmittableLazyList() {
        super(0, true, 1, null);
        this.modifier = t.INSTANCE;
        this.horizontalAlignment = Alignment.INSTANCE.c();
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d, reason: from getter */
    public t getModifier() {
        return this.modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        this.modifier = tVar;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Bundle getActivityOptions() {
        return this.activityOptions;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final void j(Bundle bundle) {
        this.activityOptions = bundle;
    }

    public final void k(int i11) {
        this.horizontalAlignment = i11;
    }

    public String toString() {
        return "EmittableLazyList(modifier=" + getModifier() + ", horizontalAlignment=" + ((Object) Alignment.b.i(this.horizontalAlignment)) + ", activityOptions=" + this.activityOptions + ", children=[\n" + a() + "\n])";
    }
}
