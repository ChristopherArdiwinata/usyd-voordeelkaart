package pl;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ol.z;

/* JADX INFO: renamed from: pl.b, reason: from toString */
/* JADX INFO: compiled from: AddressListItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lpl/b;", "Lol/z;", "", "name", "code", "", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "b", "(Ljava/lang/String;Ljava/lang/String;Z)Lpl/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "c", "d", "Z", "f", "()Z", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressListItem extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String code;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressListItem(String name, String code, boolean z11) {
        super(name);
        s.i(name, "name");
        s.i(code, "code");
        this.name = name;
        this.code = code;
        this.selected = z11;
    }

    public static /* synthetic */ AddressListItem c(AddressListItem addressListItem, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addressListItem.name;
        }
        if ((i11 & 2) != 0) {
            str2 = addressListItem.code;
        }
        if ((i11 & 4) != 0) {
            z11 = addressListItem.selected;
        }
        return addressListItem.b(str, str2, z11);
    }

    public final AddressListItem b(String name, String code, boolean selected) {
        s.i(name, "name");
        s.i(code, "code");
        return new AddressListItem(name, code, selected);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressListItem)) {
            return false;
        }
        AddressListItem addressListItem = (AddressListItem) other;
        return s.e(this.name, addressListItem.name) && s.e(this.code, addressListItem.code) && this.selected == addressListItem.selected;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.code.hashCode()) * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "AddressListItem(name=" + this.name + ", code=" + this.code + ", selected=" + this.selected + ")";
    }
}
