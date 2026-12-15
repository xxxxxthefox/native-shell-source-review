.class public Lcom/native/client/InfluxBuilderV2;
.super Ljava/lang/Object;
.source "InfluxBuilderV2.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "InfluxBuilder"


# instance fields
.field mBatchReports:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList",
            "<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mDataInternal:Ljava/lang/StringBuilder;

.field private mMeasurementName:Ljava/lang/String;

.field private mTagsInternal:Ljava/lang/StringBuilder;

.field private mTimestamp:J

.field private mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2
    .param p1, "measurementName"    # Ljava/lang/String;

    .prologue
    const/4 v0, 0x0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    .line 22
    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mTagsInternal:Ljava/lang/StringBuilder;

    .line 23
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mMeasurementName:Ljava/lang/String;

    .line 27
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    .line 32
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mBatchReports:Ljava/util/ArrayList;

    .line 33
    iput-object p1, p0, Lcom/native/client/InfluxBuilderV2;->mMeasurementName:Ljava/lang/String;

    .line 34
    sget-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mTagsInternal:Ljava/lang/StringBuilder;

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    .line 37
    return-void
.end method

.method private canSend()Z
    .locals 2

    .prologue
    .line 182
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    const/16 v1, 0x63

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxThrottleRate()I

    move-result v1

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method private getTimestampPrecision()Ljava/lang/String;
    .locals 2

    .prologue
    .line 163
    sget-object v0, Lcom/native/client/InfluxBuilderV2$2;->$SwitchMap$com$native$client$InfluxBuilderV2$TIMESTAMP_PRECISION:[I

    iget-object v1, p0, Lcom/native/client/InfluxBuilderV2;->mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    invoke-virtual {v1}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    .line 177
    const-string v0, "ms"

    :goto_0
    return-object v0

    .line 165
    :pswitch_0
    const-string v0, "n"

    goto :goto_0

    .line 167
    :pswitch_1
    const-string v0, "u"

    goto :goto_0

    .line 169
    :pswitch_2
    const-string v0, "ms"

    goto :goto_0

    .line 171
    :pswitch_3
    const-string v0, "s"

    goto :goto_0

    .line 173
    :pswitch_4
    const-string v0, "m"

    goto :goto_0

    .line 175
    :pswitch_5
    const-string v0, "h"

    goto :goto_0

    .line 163
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private removeTrailingComma(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .param p1, "input"    # Ljava/lang/String;

    .prologue
    .line 186
    const-string v1, ","

    invoke-virtual {p1, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0

    .line 187
    .local v0, "pos":I
    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    .line 188
    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    .line 190
    .end local p1    # "input":Ljava/lang/String;
    :cond_0
    return-object p1
.end method


# virtual methods
.method public addBatchReport(Lcom/native/client/InfluxBuilderV2;)Lcom/native/client/InfluxBuilderV2;
    .locals 2
    .param p1, "ib"    # Lcom/native/client/InfluxBuilderV2;

    .prologue
    .line 124
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mBatchReports:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/native/client/InfluxBuilderV2;->getDataString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    return-object p0
.end method

.method public addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;
    .locals 2
    .param p1, "key"    # Ljava/lang/String;
    .param p2, "value"    # I

    .prologue
    .line 56
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "i,"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    return-object p0
.end method

.method public addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;
    .locals 2
    .param p1, "key"    # Ljava/lang/String;
    .param p2, "value"    # J

    .prologue
    .line 51
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "i,"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    return-object p0
.end method

.method public addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;
    .locals 3
    .param p1, "key"    # Ljava/lang/String;
    .param p2, "value"    # Ljava/lang/Object;

    .prologue
    const/16 v2, 0x22

    .line 46
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    return-object p0
.end method

.method public addField(Ljava/lang/String;Z)Lcom/native/client/InfluxBuilderV2;
    .locals 2
    .param p1, "key"    # Ljava/lang/String;
    .param p2, "value"    # Z

    .prologue
    .line 61
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    return-object p0
.end method

.method public addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;
    .locals 4
    .param p1, "key"    # Ljava/lang/String;
    .param p2, "value"    # Ljava/lang/Object;

    .prologue
    .line 41
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2;->mTagsInternal:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x3d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, " "

    const-string v3, "\\ "

    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ","

    const-string v3, "\\,"

    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    return-object p0
.end method

.method public fireReport()Lcom/native/client/InfluxBuilderV2;
    .locals 1

    .prologue
    .line 77
    invoke-static {}, Lcom/native/client/InfluxV2Queue;->GetInstance()Lcom/native/client/InfluxV2Queue;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/InfluxV2Queue;->addToQueue(Lcom/native/client/InfluxBuilderV2;)V

    .line 78
    return-object p0
.end method

.method protected getDataString()Ljava/lang/String;
    .locals 6

    .prologue
    .line 131
    const-string v2, "appVersion"

    const-string v3, "2.99.99"

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 132
    const-string v2, "deviceType"

    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 133
    const-string v2, "deviceOSVersion"

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 134
    sget-object v2, Lcom/native/client/NativeSettings;->mBrowserTrackerId:Ljava/lang/String;

    if-eqz v2, :cond_0

    sget-object v2, Lcom/native/client/NativeSettings;->mBrowserTrackerId:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    .line 135
    const-string v2, "browserTrackerId"

    sget-object v3, Lcom/native/client/NativeSettings;->mBrowserTrackerId:Ljava/lang/String;

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 136
    :cond_0
    const-string v2, "platform"

    const-string v3, "Android"

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 137
    const-string v2, "reporter"

    const-string v3, "App"

    invoke-virtual {p0, v2, v3}, Lcom/native/client/InfluxBuilderV2;->addTag(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    .line 139
    iget-wide v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-nez v2, :cond_1

    .line 140
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    .line 141
    sget-object v2, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    iput-object v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .line 144
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .local v0, "batchReportsCombined":Ljava/lang/StringBuilder;
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    iget-object v2, p0, Lcom/native/client/InfluxBuilderV2;->mBatchReports:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    .line 146
    iget-object v2, p0, Lcom/native/client/InfluxBuilderV2;->mBatchReports:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 149
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lcom/native/client/InfluxBuilderV2;->mMeasurementName:Ljava/lang/String;

    .line 150
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ","

    .line 151
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/InfluxBuilderV2;->mTagsInternal:Ljava/lang/StringBuilder;

    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/native/client/InfluxBuilderV2;->removeTrailingComma(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " "

    .line 153
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/InfluxBuilderV2;->mDataInternal:Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/native/client/InfluxBuilderV2;->removeTrailingComma(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " "

    .line 155
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-wide v4, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    .line 156
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n"

    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 158
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 159
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 149
    return-object v2
.end method

.method protected internalFireReport(Lcom/native/client/InfluxV2StateListener;)V
    .locals 6
    .param p1, "listener"    # Lcom/native/client/InfluxV2StateListener;

    .prologue
    .line 82
    invoke-direct {p0}, Lcom/native/client/InfluxBuilderV2;->canSend()Z

    move-result v2

    if-nez v2, :cond_1

    .line 83
    if-eqz p1, :cond_0

    .line 84
    invoke-interface {p1}, Lcom/native/client/InfluxV2StateListener;->onReportFinished()V

    .line 121
    :cond_0
    :goto_0
    return-void

    .line 90
    :cond_1
    iget-wide v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    .line 91
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    .line 92
    sget-object v2, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    iput-object v2, p0, Lcom/native/client/InfluxBuilderV2;->mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .line 95
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "/write?db="

    .line 97
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 98
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxDatabase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "&u="

    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 100
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxUser()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "&p="

    .line 101
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 102
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxPassword()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "&precision="

    .line 103
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 104
    invoke-direct {p0}, Lcom/native/client/InfluxBuilderV2;->getTimestampPrecision()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 108
    .local v1, "url":Ljava/lang/StringBuilder;
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/native/client/InfluxBuilderV2;->getDataString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    new-instance v5, Lcom/native/client/InfluxBuilderV2$1;

    invoke-direct {v5, p0, p1}, Lcom/native/client/InfluxBuilderV2$1;-><init>(Lcom/native/client/InfluxBuilderV2;Lcom/native/client/InfluxV2StateListener;)V

    invoke-direct {v0, v2, v3, v4, v5}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 120
    .local v0, "req":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    goto :goto_0
.end method

.method public setTimestamp(J)Lcom/native/client/InfluxBuilderV2;
    .locals 1
    .param p1, "timestamp"    # J

    .prologue
    .line 66
    iput-wide p1, p0, Lcom/native/client/InfluxBuilderV2;->mTimestamp:J

    .line 67
    return-object p0
.end method

.method public setTimestampPrecision(Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;)Lcom/native/client/InfluxBuilderV2;
    .locals 0
    .param p1, "precision"    # Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .prologue
    .line 72
    iput-object p1, p0, Lcom/native/client/InfluxBuilderV2;->mTimestampPrecision:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .line 73
    return-object p0
.end method
