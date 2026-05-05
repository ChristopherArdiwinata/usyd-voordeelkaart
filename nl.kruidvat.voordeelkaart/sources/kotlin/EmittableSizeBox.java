package kotlin;

import com.adyen.threeds2.R;
import d8.k;
import d8.p;
import d8.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC1919g1;
import kotlin.Metadata;
import kotlin.collections.u;
import l6.l;
import m8.o;

/* JADX INFO: renamed from: f8.y, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: SizeBox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR(\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b\u0013\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Lf8/y;", "Ld8/p;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ll6/l;", "d", "J", "h", "()J", "j", "(J)V", "size", "Lf8/g1;", "e", "Lf8/g1;", "i", "()Lf8/g1;", "k", "(Lf8/g1;)V", "sizeMode", "Ld8/t;", "<anonymous parameter 0>", "()Ld8/t;", "(Ld8/t;)V", "modifier", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableSizeBox extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private long size;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private InterfaceC1919g1 sizeMode;

    public EmittableSizeBox() {
        super(0, false, 3, null);
        this.size = l.INSTANCE.a();
        this.sizeMode = InterfaceC1919g1.c.f27751a;
    }

    @Override // d8.k
    public k copy() {
        EmittableSizeBox emittableSizeBox = new EmittableSizeBox();
        emittableSizeBox.size = this.size;
        emittableSizeBox.sizeMode = this.sizeMode;
        List<k> listB = emittableSizeBox.b();
        List<k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return emittableSizeBox;
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d */
    public t getModifier() {
        t modifier;
        k kVar = (k) u.V0(b());
        return (kVar == null || (modifier = kVar.getModifier()) == null) ? o.b(t.INSTANCE) : modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final InterfaceC1919g1 getSizeMode() {
        return this.sizeMode;
    }

    public final void j(long j11) {
        this.size = j11;
    }

    public final void k(InterfaceC1919g1 interfaceC1919g1) {
        this.sizeMode = interfaceC1919g1;
    }

    public String toString() {
        return "EmittableSizeBox(size=" + ((Object) l.l(this.size)) + ", sizeMode=" + this.sizeMode + ", children=[\n" + a() + "\n])";
    }
}
