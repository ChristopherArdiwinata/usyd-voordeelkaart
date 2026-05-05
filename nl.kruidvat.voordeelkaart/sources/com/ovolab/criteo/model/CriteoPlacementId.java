package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementId;", "", "<init>", "()V", "", "getValue", "()Ljava/lang/String;", "value", "a", "b", "Lcom/ovolab/criteo/model/CriteoPlacementId$a;", "Lcom/ovolab/criteo/model/CriteoPlacementId$b;", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class CriteoPlacementId {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementId$a;", "Lcom/ovolab/criteo/model/CriteoPlacementId;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "stringValue", "criteo_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class a extends CriteoPlacementId {
        public final String a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementId$b;", "Lcom/ovolab/criteo/model/CriteoPlacementId;", "", "a", "I", "()I", "intValue", "criteo_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class b extends CriteoPlacementId {
        public final int a() {
            throw null;
        }
    }

    private CriteoPlacementId() {
    }

    public final String getValue() {
        if (this instanceof b) {
            return "inGrid" + ((b) this).a();
        }
        if (this instanceof a) {
            return ((a) this).a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ CriteoPlacementId(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
