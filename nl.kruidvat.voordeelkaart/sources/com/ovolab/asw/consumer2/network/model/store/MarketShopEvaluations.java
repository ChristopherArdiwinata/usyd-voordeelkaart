package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MarketShopEvaluation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0012R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations;", "Landroid/os/Parcelable;", "", "evaluationPageCount", "", "Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations$Evaluation;", "evaluations", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getEvaluationPageCount", "Ljava/util/List;", "getEvaluations", "Evaluation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MarketShopEvaluations implements Parcelable {
    public static final Parcelable.Creator<MarketShopEvaluations> CREATOR = new Creator();

    @SerializedName("evaluationPageCount")
    private final Integer evaluationPageCount;

    @SerializedName("evaluations")
    private final List<Evaluation> evaluations;

    /* JADX INFO: compiled from: MarketShopEvaluation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MarketShopEvaluations> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketShopEvaluations createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(Evaluation.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new MarketShopEvaluations(numValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketShopEvaluations[] newArray(int i11) {
            return new MarketShopEvaluations[i11];
        }
    }

    /* JADX INFO: compiled from: MarketShopEvaluation.kt */
    @Keep
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JL\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0019¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations$Evaluation;", "Landroid/os/Parcelable;", "", "comment", "date", EContextPaymentMethod.FIRST_NAME, EContextPaymentMethod.LAST_NAME, "", "grade", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/store/MarketShopEvaluations$Evaluation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getComment", "getDate", "getFirstName", "getLastName", "Ljava/lang/Integer;", "getGrade", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Evaluation implements Parcelable {
        public static final Parcelable.Creator<Evaluation> CREATOR = new Creator();

        @SerializedName("comment")
        private final String comment;

        @SerializedName("date")
        private final String date;

        @SerializedName(EContextPaymentMethod.FIRST_NAME)
        private final String firstName;

        @SerializedName("grade")
        private final Integer grade;

        @SerializedName(EContextPaymentMethod.LAST_NAME)
        private final String lastName;

        /* JADX INFO: compiled from: MarketShopEvaluation.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<Evaluation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Evaluation createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new Evaluation(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Evaluation[] newArray(int i11) {
                return new Evaluation[i11];
            }
        }

        public Evaluation() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ Evaluation copy$default(Evaluation evaluation, String str, String str2, String str3, String str4, Integer num, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = evaluation.comment;
            }
            if ((i11 & 2) != 0) {
                str2 = evaluation.date;
            }
            if ((i11 & 4) != 0) {
                str3 = evaluation.firstName;
            }
            if ((i11 & 8) != 0) {
                str4 = evaluation.lastName;
            }
            if ((i11 & 16) != 0) {
                num = evaluation.grade;
            }
            Integer num2 = num;
            String str5 = str3;
            return evaluation.copy(str, str2, str5, str4, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getComment() {
            return this.comment;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getGrade() {
            return this.grade;
        }

        public final Evaluation copy(String comment, String date, String firstName, String lastName, Integer grade) {
            return new Evaluation(comment, date, firstName, lastName, grade);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Evaluation)) {
                return false;
            }
            Evaluation evaluation = (Evaluation) other;
            return s.e(this.comment, evaluation.comment) && s.e(this.date, evaluation.date) && s.e(this.firstName, evaluation.firstName) && s.e(this.lastName, evaluation.lastName) && s.e(this.grade, evaluation.grade);
        }

        public final String getComment() {
            return this.comment;
        }

        public final String getDate() {
            return this.date;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final Integer getGrade() {
            return this.grade;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public int hashCode() {
            String str = this.comment;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.date;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.firstName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.lastName;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.grade;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Evaluation(comment=" + this.comment + ", date=" + this.date + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", grade=" + this.grade + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.comment);
            dest.writeString(this.date);
            dest.writeString(this.firstName);
            dest.writeString(this.lastName);
            Integer num = this.grade;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
        }

        public Evaluation(String str, String str2, String str3, String str4, Integer num) {
            this.comment = str;
            this.date = str2;
            this.firstName = str3;
            this.lastName = str4;
            this.grade = num;
        }

        public /* synthetic */ Evaluation(String str, String str2, String str3, String str4, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : num);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MarketShopEvaluations() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketShopEvaluations copy$default(MarketShopEvaluations marketShopEvaluations, Integer num, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = marketShopEvaluations.evaluationPageCount;
        }
        if ((i11 & 2) != 0) {
            list = marketShopEvaluations.evaluations;
        }
        return marketShopEvaluations.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEvaluationPageCount() {
        return this.evaluationPageCount;
    }

    public final List<Evaluation> component2() {
        return this.evaluations;
    }

    public final MarketShopEvaluations copy(Integer evaluationPageCount, List<Evaluation> evaluations) {
        return new MarketShopEvaluations(evaluationPageCount, evaluations);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketShopEvaluations)) {
            return false;
        }
        MarketShopEvaluations marketShopEvaluations = (MarketShopEvaluations) other;
        return s.e(this.evaluationPageCount, marketShopEvaluations.evaluationPageCount) && s.e(this.evaluations, marketShopEvaluations.evaluations);
    }

    public final Integer getEvaluationPageCount() {
        return this.evaluationPageCount;
    }

    public final List<Evaluation> getEvaluations() {
        return this.evaluations;
    }

    public int hashCode() {
        Integer num = this.evaluationPageCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Evaluation> list = this.evaluations;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MarketShopEvaluations(evaluationPageCount=" + this.evaluationPageCount + ", evaluations=" + this.evaluations + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.evaluationPageCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<Evaluation> list = this.evaluations;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<Evaluation> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public MarketShopEvaluations(Integer num, List<Evaluation> list) {
        this.evaluationPageCount = num;
        this.evaluations = list;
    }

    public /* synthetic */ MarketShopEvaluations(Integer num, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : list);
    }
}
