package nv;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PipelineUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnv/z;", "", "<init>", "(Ljava/lang/String;I)V", "COLLECTION", "COLLECTION_GROUP", "DATABASE", "DOCUMENTS", "UNKNOWN", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    public static final z COLLECTION = new z("COLLECTION", 0);
    public static final z COLLECTION_GROUP = new z("COLLECTION_GROUP", 1);
    public static final z DATABASE = new z("DATABASE", 2);
    public static final z DOCUMENTS = new z("DOCUMENTS", 3);
    public static final z UNKNOWN = new z("UNKNOWN", 4);

    static {
        z[] zVarArrA = a();
        $VALUES = zVarArrA;
        $ENTRIES = r30.b.a(zVarArrA);
    }

    private z(String str, int i11) {
    }

    private static final /* synthetic */ z[] a() {
        return new z[]{COLLECTION, COLLECTION_GROUP, DATABASE, DOCUMENTS, UNKNOWN};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }
}
