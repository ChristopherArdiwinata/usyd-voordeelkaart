package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GandalfBuyAgainComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBuyAgainComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;)V", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfBuyAgainComponent extends GandalfComponent {

    @SerializedName("button")
    private final GandalfButtonComponent button;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfBuyAgainComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    public GandalfBuyAgainComponent(GandalfButtonComponent gandalfButtonComponent) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.button = gandalfButtonComponent;
    }

    public /* synthetic */ GandalfBuyAgainComponent(GandalfButtonComponent gandalfButtonComponent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfButtonComponent);
    }
}
