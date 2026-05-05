package m8;

import com.adyen.threeds2.R;
import d8.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import m8.Alignment;

/* JADX INFO: renamed from: m8.g, reason: from toString */
/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001c\u001a\u00020\u00188\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lm8/g;", "Ld8/p;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "d", "Ld8/t;", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "Lm8/a$c;", "I", "i", "()I", "k", "(I)V", "verticalAlignment", "Lm8/a$b;", "f", "h", "j", "horizontalAlignment", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableColumn extends d8.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t modifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private int verticalAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private int horizontalAlignment;

    public EmittableColumn() {
        super(0, false, 3, null);
        this.modifier = t.INSTANCE;
        Alignment.Companion companion = Alignment.INSTANCE;
        this.verticalAlignment = companion.d();
        this.horizontalAlignment = companion.c();
    }

    @Override // d8.k
    public d8.k copy() {
        EmittableColumn emittableColumn = new EmittableColumn();
        emittableColumn.e(getModifier());
        emittableColumn.verticalAlignment = this.verticalAlignment;
        emittableColumn.horizontalAlignment = this.horizontalAlignment;
        List<d8.k> listB = emittableColumn.b();
        List<d8.k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((d8.k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return emittableColumn;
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
    public final int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public final void j(int i11) {
        this.horizontalAlignment = i11;
    }

    public final void k(int i11) {
        this.verticalAlignment = i11;
    }

    public String toString() {
        return "EmittableColumn(modifier=" + getModifier() + ", verticalAlignment=" + ((Object) Alignment.c.i(this.verticalAlignment)) + ", horizontalAlignment=" + ((Object) Alignment.b.i(this.horizontalAlignment)) + ", children=[\n" + a() + "\n])";
    }
}
