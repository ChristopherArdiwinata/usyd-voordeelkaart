package zj;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.s;

/* JADX INFO: compiled from: PayIdTypeModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lzj/b;", "Lol/s;", "Lzj/a;", "type", "", "nameResId", "<init>", "(Lzj/a;I)V", "b", "Lzj/a;", "c", "()Lzj/a;", "I", "()I", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int nameResId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a type, int i11) {
        super(i11);
        kotlin.jvm.internal.s.i(type, "type");
        this.type = type;
        this.nameResId = i11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getNameResId() {
        return this.nameResId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getType() {
        return this.type;
    }
}
