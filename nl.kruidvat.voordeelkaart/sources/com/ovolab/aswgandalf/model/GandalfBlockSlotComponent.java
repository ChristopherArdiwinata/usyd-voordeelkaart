package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX INFO: compiled from: GandalfBlockSlotComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "<init>", "()V", "verticalLength", "Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent$Size;", "getVerticalLength", "()Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent$Size;", "horizontalLength", "getHorizontalLength", "Size", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class GandalfBlockSlotComponent extends GandalfComponent {

    @SerializedName("horizontalLength")
    private final Size horizontalLength;

    @SerializedName("verticalLength")
    private final Size verticalLength;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: GandalfBlockSlotComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent$Size;", "", "<init>", "(Ljava/lang/String;I)V", "SHORT", "LONG", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Size {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ Size[] $VALUES;
        public static final Size SHORT = new Size("SHORT", 0);
        public static final Size LONG = new Size("LONG", 1);

        private static final /* synthetic */ Size[] $values() {
            return new Size[]{SHORT, LONG};
        }

        static {
            Size[] sizeArr$values = $values();
            $VALUES = sizeArr$values;
            $ENTRIES = b.a(sizeArr$values);
        }

        private Size(String str, int i11) {
        }

        public static a<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }
    }

    public GandalfBlockSlotComponent() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public final Size getHorizontalLength() {
        return this.horizontalLength;
    }

    public final Size getVerticalLength() {
        return this.verticalLength;
    }
}
