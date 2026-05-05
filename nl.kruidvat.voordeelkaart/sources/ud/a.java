package ud;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.c0;
import ol.f;
import rd.h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BacsDirectDebitViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lud/a;", "", "Lol/f;", "", "buttonTextResId", "<init>", "(Ljava/lang/String;II)V", "I", "a", "()I", "Lol/c0;", "viewProvider", "Lol/c0;", "b", "()Lol/c0;", "INPUT", "CONFIRMATION", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int buttonTextResId;
    private final c0 viewProvider = d.f75903a;
    public static final a INPUT = new a("INPUT", 0, h.f65640d);
    public static final a CONFIRMATION = new a("CONFIRMATION", 1, h.f65638b);

    static {
        a[] aVarArrD = d();
        $VALUES = aVarArrD;
        $ENTRIES = r30.b.a(aVarArrD);
    }

    private a(String str, int i11, int i12) {
        this.buttonTextResId = i12;
    }

    private static final /* synthetic */ a[] d() {
        return new a[]{INPUT, CONFIRMATION};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    @Override // ol.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getButtonTextResId() {
        return this.buttonTextResId;
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public c0 getViewProvider() {
        return this.viewProvider;
    }

    @Override // ol.f
    public ol.h c() {
        return f.b.a(this);
    }
}
