package m8;

import com.adyen.threeds2.R;
import d8.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: m8.f, reason: from toString */
/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lm8/f;", "Ld8/p;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "d", "Ld8/t;", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "Lm8/a;", "Lm8/a;", "h", "()Lm8/a;", "i", "(Lm8/a;)V", "contentAlignment", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableBox extends d8.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t modifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private Alignment contentAlignment;

    public EmittableBox() {
        super(0, false, 3, null);
        this.modifier = t.INSTANCE;
        this.contentAlignment = Alignment.INSTANCE.e();
    }

    @Override // d8.k
    public d8.k copy() {
        EmittableBox emittableBox = new EmittableBox();
        emittableBox.e(getModifier());
        emittableBox.contentAlignment = this.contentAlignment;
        List<d8.k> listB = emittableBox.b();
        List<d8.k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((d8.k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return emittableBox;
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
    public final Alignment getContentAlignment() {
        return this.contentAlignment;
    }

    public final void i(Alignment alignment) {
        this.contentAlignment = alignment;
    }

    public String toString() {
        return "EmittableBox(modifier=" + getModifier() + ", contentAlignment=" + this.contentAlignment + "children=[\n" + a() + "\n])";
    }
}
