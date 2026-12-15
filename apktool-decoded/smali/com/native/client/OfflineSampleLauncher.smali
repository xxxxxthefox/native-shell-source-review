.class public final Lcom/native/client/OfflineSampleLauncher;
.super Ljava/lang/Object;
.source "OfflineSampleLauncher.java"


# static fields
.field private static final ASSET_PATH:Ljava/lang/String; = "places/offline-large-ground.rbxlx"

.field private static final BUNDLED_MODEL_ASSET:Ljava/lang/String; = "places/2011-natural-disasters-survival.rbxm"

.field private static final BUNDLED_MODEL_FILENAME:Ljava/lang/String; = "2011-natural-disasters-survival.rbxm"

.field private static final BUNDLED_MODEL_SHA256:Ljava/lang/String; = "b96a654131cb8453a51b12997b7330c66257f66c248093dfed8657f574c9d491"

.field private static final BUNDLED_MODEL_SIZE:J = 0x15060c6L

.field private static final MAX_BUNDLED_MODEL_BYTES:J = 0x4000000L

.field public static final MAX_LOCAL_PLACE_BYTES:J = 0x8000000L

.field private static final NO_AUDIO_MARKER:Ljava/lang/String; = "native_test_no_audio_backend"

.field private static final NO_AUDIO_MESSAGE:Ljava/lang/String; = "\u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0646\u0633\u062e\u0629 \u0627\u062e\u062a\u0628\u0627\u0631 \u0635\u0627\u0645\u062a\u0629 \u0648\u0644\u064a\u0633\u062a \u0645\u0643\u062a\u0628\u0629 FMOD \u0623\u0635\u0644\u064a\u0629\u061b \u0623\u0648\u0642\u0641\u062a \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629."

.field private static final SAMPLE_FILENAME:Ljava/lang/String; = "offline-large-ground.rbxlx"

.field private static final SAMPLE_SHA256:Ljava/lang/String; = "5d31c5e38b4f1642adc634d2f57ac303516f5dd46e094cd4e88d03fe93a7f796"

.field private static final SAMPLE_SIZE:J = 0x5aaL


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V
    .locals 0
    .param p0, "x0"    # Landroid/app/Activity;
    .param p1, "x1"    # Ljava/io/File;
    .param p2, "x2"    # Z
    .param p3, "x3"    # Z
    .param p4, "x4"    # Ljava/io/File;

    .prologue
    .line 20
    invoke-static {p0, p1, p2, p3, p4}, Lcom/native/client/OfflineSampleLauncher;->launchSample(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V

    return-void
.end method

.method private static buildPrefixTable([B)[I
    .locals 5
    .param p0, "pattern"    # [B

    .prologue
    .line 380
    array-length v3, p0

    new-array v2, v3, [I

    .line 381
    .local v2, "prefix":[I
    const/4 v1, 0x0

    .line 382
    .local v1, "matched":I
    const/4 v0, 0x1

    .local v0, "i":I
    :goto_0
    array-length v3, p0

    if-ge v0, v3, :cond_2

    .line 383
    :goto_1
    if-lez v1, :cond_0

    aget-byte v3, p0, v0

    aget-byte v4, p0, v1

    if-eq v3, v4, :cond_0

    .line 384
    add-int/lit8 v3, v1, -0x1

    aget v1, v2, v3

    goto :goto_1

    .line 386
    :cond_0
    aget-byte v3, p0, v0

    aget-byte v4, p0, v1

    if-ne v3, v4, :cond_1

    .line 387
    add-int/lit8 v1, v1, 0x1

    .line 389
    :cond_1
    aput v1, v2, v0

    .line 382
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 391
    :cond_2
    return-object v2
.end method

.method private static containsNoAudioMarker(Ljava/io/File;)Z
    .locals 10
    .param p0, "library"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 352
    const-string v8, "native_test_no_audio_backend"

    const-string v9, "US-ASCII"

    invoke-virtual {v8, v9}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v5

    .line 353
    .local v5, "pattern":[B
    invoke-static {v5}, Lcom/native/client/OfflineSampleLauncher;->buildPrefixTable([B)[I

    move-result-object v6

    .line 354
    .local v6, "prefix":[I
    const/4 v4, 0x0

    .line 355
    .local v4, "matched":I
    new-instance v3, Ljava/io/FileInputStream;

    invoke-direct {v3, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 357
    .local v3, "input":Ljava/io/InputStream;
    const/16 v8, 0x1000

    :try_start_0
    new-array v0, v8, [B

    .line 359
    .local v0, "buffer":[B
    :cond_0
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    .local v1, "count":I
    const/4 v8, -0x1

    if-eq v1, v8, :cond_3

    .line 360
    const/4 v2, 0x0

    .local v2, "i":I
    :goto_0
    if-ge v2, v1, :cond_0

    .line 361
    aget-byte v7, v0, v2

    .line 362
    .local v7, "value":B
    :goto_1
    if-lez v4, :cond_1

    aget-byte v8, v5, v4

    if-eq v7, v8, :cond_1

    .line 363
    add-int/lit8 v8, v4, -0x1

    aget v4, v6, v8

    goto :goto_1

    .line 365
    :cond_1
    aget-byte v8, v5, v4

    if-ne v7, v8, :cond_2

    .line 366
    add-int/lit8 v4, v4, 0x1

    .line 367
    array-length v8, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v4, v8, :cond_2

    .line 368
    const/4 v8, 0x1

    .line 375
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    .line 373
    .end local v2    # "i":I
    .end local v7    # "value":B
    :goto_2
    return v8

    .line 360
    .restart local v2    # "i":I
    .restart local v7    # "value":B
    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 373
    .end local v2    # "i":I
    .end local v7    # "value":B
    :cond_3
    const/4 v8, 0x0

    .line 375
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    goto :goto_2

    .end local v0    # "buffer":[B
    .end local v1    # "count":I
    :catchall_0
    move-exception v8

    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    .line 376
    throw v8
.end method

.method private static copyAndVerifyAsset(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    .locals 15
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "assetPath"    # Ljava/lang/String;
    .param p2, "target"    # Ljava/io/File;
    .param p3, "expectedSize"    # J
    .param p5, "expectedSha256"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .prologue
    .line 304
    const-string v12, "SHA-256"

    invoke-static {v12}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v4

    .line 305
    .local v4, "digest":Ljava/security/MessageDigest;
    new-instance v9, Ljava/io/File;

    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v12

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    const-string v14, ".tmp"

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-direct {v9, v12, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 306
    .local v9, "temporary":Ljava/io/File;
    const/4 v6, 0x0

    .line 307
    .local v6, "input":Ljava/io/InputStream;
    const/4 v7, 0x0

    .line 308
    .local v7, "output":Ljava/io/FileOutputStream;
    const-wide/16 v10, 0x0

    .line 310
    .local v10, "total":J
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v12

    move-object/from16 v0, p1

    invoke-virtual {v12, v0}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v6

    .line 311
    new-instance v8, Ljava/io/FileOutputStream;

    const/4 v12, 0x0

    invoke-direct {v8, v9, v12}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 312
    .end local v7    # "output":Ljava/io/FileOutputStream;
    .local v8, "output":Ljava/io/FileOutputStream;
    const/16 v12, 0x2000

    :try_start_1
    new-array v2, v12, [B

    .line 314
    .local v2, "buffer":[B
    :goto_0
    invoke-virtual {v6, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    .local v3, "count":I
    const/4 v12, -0x1

    if-eq v3, v12, :cond_3

    .line 315
    int-to-long v12, v3

    add-long/2addr v10, v12

    .line 316
    const-wide/32 v12, 0x4000000

    cmp-long v12, v10, v12

    if-lez v12, :cond_2

    .line 317
    new-instance v12, Ljava/io/IOException;

    const-string v13, "The bundled model exceeds the 64 MB limit"

    invoke-direct {v12, v13}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v12
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 324
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catch_0
    move-exception v5

    move-object v7, v8

    .line 325
    .end local v8    # "output":Ljava/io/FileOutputStream;
    .local v5, "e":Ljava/io/IOException;
    .restart local v7    # "output":Ljava/io/FileOutputStream;
    :goto_1
    :try_start_2
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    .line 326
    throw v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 328
    .end local v5    # "e":Ljava/io/IOException;
    :catchall_0
    move-exception v12

    :goto_2
    if-eqz v6, :cond_0

    .line 329
    :try_start_3
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 331
    :cond_0
    :goto_3
    if-eqz v7, :cond_1

    .line 332
    :try_start_4
    invoke-virtual {v7}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 334
    :cond_1
    :goto_4
    throw v12

    .line 319
    .end local v7    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v8    # "output":Ljava/io/FileOutputStream;
    :cond_2
    const/4 v12, 0x0

    :try_start_5
    invoke-virtual {v8, v2, v12, v3}, Ljava/io/FileOutputStream;->write([BII)V

    .line 320
    const/4 v12, 0x0

    invoke-virtual {v4, v2, v12, v3}, Ljava/security/MessageDigest;->update([BII)V

    goto :goto_0

    .line 328
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catchall_1
    move-exception v12

    move-object v7, v8

    .end local v8    # "output":Ljava/io/FileOutputStream;
    .restart local v7    # "output":Ljava/io/FileOutputStream;
    goto :goto_2

    .line 322
    .end local v7    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v8    # "output":Ljava/io/FileOutputStream;
    :cond_3
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->flush()V

    .line 323
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v12

    invoke-virtual {v12}, Ljava/io/FileDescriptor;->sync()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 328
    if-eqz v6, :cond_4

    .line 329
    :try_start_6
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 331
    :cond_4
    :goto_5
    if-eqz v8, :cond_5

    .line 332
    :try_start_7
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 335
    :cond_5
    :goto_6
    cmp-long v12, v10, p3

    if-nez v12, :cond_6

    invoke-virtual {v4}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v12

    invoke-static {v12}, Lcom/native/client/OfflineSampleLauncher;->toHex([B)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v0, p5

    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_7

    .line 336
    :cond_6
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    .line 337
    new-instance v12, Ljava/io/IOException;

    const-string v13, "Bundled model SHA-256 verification failed"

    invoke-direct {v12, v13}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v12

    .line 339
    :cond_7
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->exists()Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->delete()Z

    move-result v12

    if-nez v12, :cond_8

    .line 340
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    .line 341
    new-instance v12, Ljava/io/IOException;

    const-string v13, "Could not replace the previous bundled model"

    invoke-direct {v12, v13}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v12

    .line 343
    :cond_8
    move-object/from16 v0, p2

    invoke-virtual {v9, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v12

    if-nez v12, :cond_9

    .line 344
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    .line 345
    new-instance v12, Ljava/io/IOException;

    const-string v13, "Could not install the verified bundled model"

    invoke-direct {v12, v13}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v12

    .line 347
    :cond_9
    const-string v12, "LOCAL_MODEL_COPY"

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "\u0627\u0643\u062a\u0645\u0644 \u0646\u0633\u062e \u0627\u0644\u0646\u0645\u0648\u0630\u062c \u0648\u0627\u0644\u062a\u062d\u0642\u0642\u061b bytes="

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v13

    const-string v14, ", sha256="

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    move-object/from16 v0, p5

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v12, v13}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    return-void

    .line 329
    :catch_1
    move-exception v12

    goto :goto_5

    .line 332
    :catch_2
    move-exception v12

    goto :goto_6

    .line 329
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    .end local v8    # "output":Ljava/io/FileOutputStream;
    .restart local v7    # "output":Ljava/io/FileOutputStream;
    :catch_3
    move-exception v13

    goto/16 :goto_3

    .line 332
    :catch_4
    move-exception v13

    goto/16 :goto_4

    .line 324
    :catch_5
    move-exception v5

    goto/16 :goto_1
.end method

.method private static copyAndVerifySample(Landroid/app/Activity;Ljava/io/File;)V
    .locals 12
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "target"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .prologue
    .line 257
    const-string v7, "SAMPLE_COPY"

    const-string v10, "\u0641\u062a\u062d \u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0645\u0636\u0645\u0651\u0646: places/offline-large-ground.rbxlx"

    invoke-static {v7, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 258
    const-string v7, "SHA-256"

    invoke-static {v7}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v2

    .line 259
    .local v2, "digest":Ljava/security/MessageDigest;
    new-instance v6, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v7

    const-string v10, "offline-large-ground.rbxlx.tmp"

    invoke-direct {v6, v7, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 260
    .local v6, "temporary":Ljava/io/File;
    const/4 v3, 0x0

    .line 261
    .local v3, "input":Ljava/io/InputStream;
    const/4 v4, 0x0

    .line 262
    .local v4, "output":Ljava/io/FileOutputStream;
    const-wide/16 v8, 0x0

    .line 264
    .local v8, "total":J
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    const-string v10, "places/offline-large-ground.rbxlx"

    invoke-virtual {v7, v10}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v3

    .line 265
    new-instance v5, Ljava/io/FileOutputStream;

    const/4 v7, 0x0

    invoke-direct {v5, v6, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    .end local v4    # "output":Ljava/io/FileOutputStream;
    .local v5, "output":Ljava/io/FileOutputStream;
    const/16 v7, 0x2000

    :try_start_1
    new-array v0, v7, [B

    .line 268
    .local v0, "buffer":[B
    :goto_0
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    .local v1, "count":I
    const/4 v7, -0x1

    if-eq v1, v7, :cond_0

    .line 269
    const/4 v7, 0x0

    invoke-virtual {v5, v0, v7, v1}, Ljava/io/FileOutputStream;->write([BII)V

    .line 270
    const/4 v7, 0x0

    invoke-virtual {v2, v0, v7, v1}, Ljava/security/MessageDigest;->update([BII)V

    .line 271
    int-to-long v10, v1

    add-long/2addr v8, v10

    goto :goto_0

    .line 273
    :cond_0
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->flush()V

    .line 274
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v7

    invoke-virtual {v7}, Ljava/io/FileDescriptor;->sync()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 276
    if-eqz v3, :cond_1

    .line 277
    :try_start_2
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 279
    :cond_1
    :goto_1
    if-eqz v5, :cond_2

    .line 280
    :try_start_3
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 284
    :cond_2
    :goto_2
    const-wide/16 v10, 0x5aa

    cmp-long v7, v8, v10

    if-nez v7, :cond_3

    const-string v7, "5d31c5e38b4f1642adc634d2f57ac303516f5dd46e094cd4e88d03fe93a7f796"

    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v10

    invoke-static {v10}, Lcom/native/client/OfflineSampleLauncher;->toHex([B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6

    .line 285
    :cond_3
    const-string v7, "SAMPLE_COPY"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u0641\u0634\u0644 \u0627\u0644\u062a\u062d\u0642\u0642: actualBytes="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v7, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 287
    new-instance v7, Ljava/io/IOException;

    const-string v10, "Local sample SHA-256 verification failed"

    invoke-direct {v7, v10}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v7

    .line 276
    .end local v0    # "buffer":[B
    .end local v1    # "count":I
    .end local v5    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    :catchall_0
    move-exception v7

    :goto_3
    if-eqz v3, :cond_4

    .line 277
    :try_start_4
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 279
    :cond_4
    :goto_4
    if-eqz v4, :cond_5

    .line 280
    :try_start_5
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 282
    :cond_5
    :goto_5
    throw v7

    .line 289
    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v0    # "buffer":[B
    .restart local v1    # "count":I
    .restart local v5    # "output":Ljava/io/FileOutputStream;
    :cond_6
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v7

    if-nez v7, :cond_7

    .line 290
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 291
    new-instance v7, Ljava/io/IOException;

    const-string v10, "Could not replace old local sample"

    invoke-direct {v7, v10}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v7

    .line 293
    :cond_7
    invoke-virtual {v6, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v7

    if-nez v7, :cond_8

    .line 294
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 295
    new-instance v7, Ljava/io/IOException;

    const-string v10, "Could not install verified local sample"

    invoke-direct {v7, v10}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v7

    .line 297
    :cond_8
    const-string v7, "SAMPLE_COPY"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u0627\u0643\u062a\u0645\u0644 \u0627\u0644\u0646\u0633\u062e \u0648\u0627\u0644\u062a\u062d\u0642\u0642\u061b bytes="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", sha256="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, "5d31c5e38b4f1642adc634d2f57ac303516f5dd46e094cd4e88d03fe93a7f796"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v7, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    return-void

    .line 277
    :catch_0
    move-exception v7

    goto/16 :goto_1

    .line 280
    :catch_1
    move-exception v7

    goto/16 :goto_2

    .line 277
    .end local v0    # "buffer":[B
    .end local v1    # "count":I
    .end local v5    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    :catch_2
    move-exception v10

    goto :goto_4

    .line 280
    :catch_3
    move-exception v10

    goto :goto_5

    .line 276
    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v5    # "output":Ljava/io/FileOutputStream;
    :catchall_1
    move-exception v7

    move-object v4, v5

    .end local v5    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    goto :goto_3
.end method

.method public static getRuntimeProblem(Landroid/content/Context;)Ljava/lang/String;
    .locals 1
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 182
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/native/client/OfflineSampleLauncher;->getRuntimeProblem(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static getRuntimeProblem(Landroid/content/Context;Z)Ljava/lang/String;
    .locals 11
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "allowNoAudioGraphicsTest"    # Z

    .prologue
    .line 186
    new-instance v5, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v7

    iget-object v7, v7, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;

    invoke-direct {v5, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 187
    .local v5, "libraryDirectory":Ljava/io/File;
    new-instance v1, Ljava/io/File;

    const-string v7, "libnative.so"

    invoke-direct {v1, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 188
    .local v1, "engine":Ljava/io/File;
    const-string v7, "RUNTIME_CHECK"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "libnative.so exists="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", bytes="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    .line 189
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v8

    :goto_0
    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 188
    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    move-result v7

    if-nez v7, :cond_1

    .line 191
    const-string v7, "\u0645\u0644\u0641 \u0645\u062d\u0631\u0643 Native \u0627\u0644\u0623\u0635\u0644\u064a libnative.so \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f \u0641\u064a \u0647\u0630\u0627 \u0627\u0644\u0628\u0646\u0627\u0621."

    .line 217
    :goto_1
    return-object v7

    .line 189
    :cond_0
    const-wide/16 v8, 0x0

    goto :goto_0

    .line 194
    :cond_1
    new-instance v2, Ljava/io/File;

    const-string v7, "libfmod.so"

    invoke-direct {v2, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 195
    .local v2, "fmod":Ljava/io/File;
    new-instance v3, Ljava/io/File;

    const-string v7, "libfmodL.so"

    invoke-direct {v3, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 196
    .local v3, "fmodLogging":Ljava/io/File;
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v7

    if-eqz v7, :cond_2

    move-object v6, v2

    .line 197
    .local v6, "selectedLibrary":Ljava/io/File;
    :goto_2
    const-string v7, "RUNTIME_CHECK"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "libfmod.so exists="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", libfmodL.so exists="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 198
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", selected="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 199
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 197
    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    invoke-virtual {v6}, Ljava/io/File;->isFile()Z

    move-result v7

    if-nez v7, :cond_3

    .line 201
    const-string v7, "\u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0623\u0635\u0644\u064a\u0629 \u0627\u0644\u0645\u0637\u0644\u0648\u0628\u0629 \u0644\u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0645\u062d\u0631\u0643 \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f\u0629."

    goto :goto_1

    .end local v6    # "selectedLibrary":Ljava/io/File;
    :cond_2
    move-object v6, v3

    .line 196
    goto :goto_2

    .line 205
    .restart local v6    # "selectedLibrary":Ljava/io/File;
    :cond_3
    :try_start_0
    invoke-static {v6}, Lcom/native/client/OfflineSampleLauncher;->containsNoAudioMarker(Ljava/io/File;)Z

    move-result v4

    .line 206
    .local v4, "hasNoAudioMarker":Z
    const-string v7, "RUNTIME_CHECK"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "\u0627\u062e\u062a\u0628\u0627\u0631 \u0645\u0643\u062a\u0628\u0629 \u0627\u0644\u0635\u0648\u062a: noAudioMarker="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", debuggable="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 207
    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->isDebuggable(Landroid/content/Context;)Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 206
    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    if-eqz v4, :cond_5

    .line 209
    if-eqz p1, :cond_4

    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->isDebuggable(Landroid/content/Context;)Z

    move-result v7

    if-nez v7, :cond_5

    .line 210
    :cond_4
    const-string v7, "\u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0646\u0633\u062e\u0629 \u0627\u062e\u062a\u0628\u0627\u0631 \u0635\u0627\u0645\u062a\u0629 \u0648\u0644\u064a\u0633\u062a \u0645\u0643\u062a\u0628\u0629 FMOD \u0623\u0635\u0644\u064a\u0629\u061b \u0623\u0648\u0642\u0641\u062a \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629."
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_1

    .line 213
    .end local v4    # "hasNoAudioMarker":Z
    :catch_0
    move-exception v0

    .line 214
    .local v0, "e":Ljava/io/IOException;
    const-string v7, "FMOD_LIBRARY_CHECK_FAILED"

    invoke-static {v7, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 215
    const-string v7, "\u062a\u0639\u0630\u0651\u0631 \u0641\u062d\u0635 \u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0642\u0628\u0644 \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629."

    goto/16 :goto_1

    .line 217
    .end local v0    # "e":Ljava/io/IOException;
    .restart local v4    # "hasNoAudioMarker":Z
    :cond_5
    const/4 v7, 0x0

    goto/16 :goto_1
.end method

.method private static isDebuggable(Landroid/content/Context;)Z
    .locals 1
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 221
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static launch(Landroid/app/Activity;)V
    .locals 2
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 40
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;ZLjava/io/File;)V

    .line 41
    return-void
.end method

.method private static launch(Landroid/app/Activity;ZLjava/io/File;)V
    .locals 9
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "diagnosticsEnabled"    # Z
    .param p2, "modelFile"    # Ljava/io/File;

    .prologue
    const/4 v8, 0x0

    .line 107
    new-instance v2, Ljava/io/File;

    invoke-virtual {p0}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v3

    const-string v4, "offline-large-ground.rbxlx"

    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 108
    .local v2, "target":Ljava/io/File;
    const-string v3, "SAMPLE"

    const-string v4, "\u0628\u062f\u0621 \u0646\u0633\u062e \u0627\u0644\u0639\u064a\u0646\u0629 \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0648\u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646\u0647\u0627: places/offline-large-ground.rbxlx"

    invoke-static {v3, v4}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    :try_start_0
    invoke-static {p0, v2}, Lcom/native/client/OfflineSampleLauncher;->copyAndVerifySample(Landroid/app/Activity;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1

    .line 121
    const-string v3, "SAMPLE"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "\u062a\u0645 \u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 \u0627\u0644\u0639\u064a\u0646\u0629\u061b bytes="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", readable="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 122
    invoke-virtual {v2}, Ljava/io/File;->canRead()Z

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", path="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 121
    invoke-static {v3, v4}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->getRuntimeProblem(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 124
    .local v1, "runtimeProblem":Ljava/lang/String;
    if-eqz v1, :cond_1

    .line 125
    const-string v3, "RUNTIME_CHECK"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "\u0641\u0634\u0644 \u0641\u062d\u0635 \u0627\u0644\u0645\u062a\u0637\u0644\u0628\u0627\u062a: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    const-string v3, "\u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0646\u0633\u062e\u0629 \u0627\u062e\u062a\u0628\u0627\u0631 \u0635\u0627\u0645\u062a\u0629 \u0648\u0644\u064a\u0633\u062a \u0645\u0643\u062a\u0628\u0629 FMOD \u0623\u0635\u0644\u064a\u0629\u061b \u0623\u0648\u0642\u0641\u062a \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629."

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->isDebuggable(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 127
    invoke-static {p0, v2, p1, p2, v8}, Lcom/native/client/OfflineSampleLauncher;->showNoAudioTestConfirmation(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;Z)V

    .line 135
    .end local v1    # "runtimeProblem":Ljava/lang/String;
    :goto_0
    return-void

    .line 111
    :catch_0
    move-exception v0

    .line 112
    .local v0, "e":Ljava/io/IOException;
    const-string v3, "SAMPLE_COPY_FAILED"

    invoke-static {v3, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    const-string v3, "\u062a\u0639\u0630\u0651\u0631 \u062a\u062c\u0647\u064a\u0632 \u0645\u0644\u0641 \u0627\u0644\u0639\u064a\u0646\u0629 \u0627\u0644\u0645\u062d\u0644\u064a\u0629 \u0648\u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646\u0647."

    invoke-static {p0, v3}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0

    .line 115
    .end local v0    # "e":Ljava/io/IOException;
    :catch_1
    move-exception v0

    .line 116
    .local v0, "e":Ljava/security/NoSuchAlgorithmException;
    const-string v3, "SAMPLE_HASH_FAILED"

    invoke-static {v3, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 117
    const-string v3, "\u062a\u0639\u0630\u0651\u0631 \u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 \u0633\u0644\u0627\u0645\u0629 \u0645\u0644\u0641 \u0627\u0644\u0639\u064a\u0646\u0629."

    invoke-static {p0, v3}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0

    .line 129
    .end local v0    # "e":Ljava/security/NoSuchAlgorithmException;
    .restart local v1    # "runtimeProblem":Ljava/lang/String;
    :cond_0
    invoke-static {p0, v1}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0

    .line 134
    :cond_1
    invoke-static {p0, v2, v8, p1, p2}, Lcom/native/client/OfflineSampleLauncher;->launchSample(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V

    goto :goto_0
.end method

.method public static launchBundledConvertedModel(Landroid/app/Activity;)V
    .locals 7
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 80
    new-instance v3, Ljava/io/File;

    invoke-virtual {p0}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "2011-natural-disasters-survival.rbxm"

    invoke-direct {v3, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 81
    .local v3, "model":Ljava/io/File;
    const-string v1, "\u0627\u0644\u0645\u0633\u062a\u062e\u062f\u0645 \u0627\u062e\u062a\u0627\u0631 \u062a\u0634\u063a\u064a\u0644 \u0646\u0645\u0648\u0630\u062c \u0627\u0644\u0643\u0648\u0627\u0631\u062b \u0627\u0644\u0645\u0636\u0645\u0651\u0646 \u0644\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 \u062a\u062d\u0645\u064a\u0644 RBXM"

    invoke-static {p0, v1}, Lcom/native/client/StartupDiagnostics;->beginSession(Landroid/content/Context;Ljava/lang/String;)V

    .line 82
    const-string v1, "LOCAL_MODEL"

    const-string v2, "\u0628\u062f\u0621 \u062a\u062c\u0647\u064a\u0632 \u0646\u0645\u0648\u0630\u062c RBXM \u0627\u0644\u0645\u0636\u0645\u0651\u0646: places/2011-natural-disasters-survival.rbxm"

    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    :try_start_0
    const-string v2, "places/2011-natural-disasters-survival.rbxm"

    const-wide/32 v4, 0x15060c6

    const-string v6, "b96a654131cb8453a51b12997b7330c66257f66c248093dfed8657f574c9d491"

    move-object v1, p0

    invoke-static/range {v1 .. v6}, Lcom/native/client/OfflineSampleLauncher;->copyAndVerifyAsset(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;JLjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1

    .line 95
    const-string v1, "LOCAL_MODEL_SELECTED"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "asset=places/2011-natural-disasters-survival.rbxm, path="

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 96
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, ", bytes="

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v3}, Ljava/io/File;->length()J

    move-result-wide v4

    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, ", sha256="

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, "b96a654131cb8453a51b12997b7330c66257f66c248093dfed8657f574c9d491"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 95
    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    const/4 v1, 0x1

    invoke-static {p0, v1, v3}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;ZLjava/io/File;)V

    .line 99
    :goto_0
    return-void

    .line 86
    :catch_0
    move-exception v0

    .line 87
    .local v0, "e":Ljava/io/IOException;
    const-string v1, "LOCAL_MODEL_COPY_FAILED"

    invoke-static {v1, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    const-string v1, "\u062a\u0639\u0630\u0651\u0631 \u062a\u062c\u0647\u064a\u0632 \u0645\u0644\u0641 \u0627\u0644\u0646\u0645\u0648\u0630\u062c \u0627\u0644\u0645\u0636\u0645\u0651\u0646 \u0648\u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646\u0647."

    invoke-static {p0, v1}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0

    .line 90
    .end local v0    # "e":Ljava/io/IOException;
    :catch_1
    move-exception v0

    .line 91
    .local v0, "e":Ljava/security/NoSuchAlgorithmException;
    const-string v1, "LOCAL_MODEL_HASH_FAILED"

    invoke-static {v1, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    const-string v1, "\u062a\u0639\u0630\u0651\u0631 \u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 \u0633\u0644\u0627\u0645\u0629 \u0645\u0644\u0641 \u0627\u0644\u0646\u0645\u0648\u0630\u062c \u0627\u0644\u0645\u0636\u0645\u0651\u0646."

    invoke-static {p0, v1}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0
.end method

.method private static launchSample(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V
    .locals 8
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "target"    # Ljava/io/File;
    .param p2, "allowNoAudioGraphicsTest"    # Z
    .param p3, "diagnosticsEnabled"    # Z
    .param p4, "modelFile"    # Ljava/io/File;

    .prologue
    const/16 v7, 0x14

    const/4 v6, 0x0

    .line 139
    if-eqz p4, :cond_1

    invoke-virtual {p4}, Ljava/io/File;->isFile()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p4}, Ljava/io/File;->canRead()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 140
    invoke-virtual {p4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v4, ".rbxm"

    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 141
    :cond_0
    const-string v3, "LOCAL_MODEL_VALIDATION_FAILED"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "path="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {p4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", exists="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 142
    invoke-virtual {p4}, Ljava/io/File;->isFile()Z

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", readable="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {p4}, Ljava/io/File;->canRead()Z

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ", rbxmExtension="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 143
    invoke-virtual {p4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    const-string v6, ".rbxm"

    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 141
    invoke-static {v3, v4}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    const-string v3, "\u0645\u0644\u0641 \u0646\u0645\u0648\u0630\u062c \u200e.rbxm \u0627\u0644\u0645\u062d\u0644\u064a \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f \u0623\u0648 \u063a\u064a\u0631 \u0642\u0627\u0628\u0644 \u0644\u0644\u0642\u0631\u0627\u0621\u0629."

    invoke-static {p0, v3}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    .line 179
    :goto_0
    return-void

    .line 147
    :cond_1
    const-string v4, "LAUNCH"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "\u0628\u062f\u0621 ActivityGlView \u0644\u0644\u0639\u064a\u0646\u0629 \u0627\u0644\u0645\u062d\u0644\u064a\u0629\u061b diagnostics="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v5, ", allowNoAudioGraphicsTest="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v5, ", localModel="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    if-nez p4, :cond_4

    const-string v3, "<none>"

    .line 149
    :goto_1
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 147
    invoke-static {v4, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    new-instance v0, Landroid/content/Intent;

    const-class v3, Lcom/native/client/ActivityGlView;

    invoke-direct {v0, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 151
    .local v0, "intent":Landroid/content/Intent;
    const/high16 v3, 0x14000000

    invoke-virtual {v0, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 152
    const-string v3, "offline_local_profile"

    invoke-virtual {p0, v3, v6}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 154
    .local v2, "profile":Landroid/content/SharedPreferences;
    const-string v3, "player_name"

    const-string v4, "Player"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 155
    .local v1, "playerName":Ljava/lang/String;
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_5

    .line 156
    :cond_2
    const-string v1, "Player"

    .line 160
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-le v3, v7, :cond_3

    .line 161
    invoke-virtual {v1, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 163
    :cond_3
    const-string v3, "native_placeId"

    invoke-virtual {v0, v3, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 164
    const-string v3, "native_userId"

    invoke-virtual {v0, v3, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 165
    const-string v3, "native_accessCode"

    const-string v4, ""

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 166
    const-string v3, "native_gameId"

    const-string v4, ""

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 167
    const-string v3, "native_joinRequestType"

    const/4 v4, -0x1

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 168
    const-string v3, "native_local_place_path"

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    const-string v4, "native_local_model_path"

    if-nez p4, :cond_6

    const-string v3, ""

    :goto_3
    invoke-virtual {v0, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 170
    const-string v3, "native_local_player_name"

    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 171
    const-string v3, "native_local_avatar_preset"

    const-string v4, "avatar_preset"

    .line 172
    invoke-interface {v2, v4, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    .line 171
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 173
    const-string v3, "native_launcher_pid"

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v4

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 174
    const-string v3, "native_launcher_debugger_attached"

    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z

    move-result v4

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 175
    const-string v3, "native_offline_demo"

    const/4 v4, 0x1

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 176
    const-string v3, "native_allow_no_audio_graphics_test"

    invoke-virtual {v0, v3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 177
    const-string v3, "native_diagnostics_enabled"

    invoke-virtual {v0, v3, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 178
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_0

    .line 149
    .end local v0    # "intent":Landroid/content/Intent;
    .end local v1    # "playerName":Ljava/lang/String;
    .end local v2    # "profile":Landroid/content/SharedPreferences;
    :cond_4
    invoke-virtual {p4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    goto/16 :goto_1

    .line 158
    .restart local v0    # "intent":Landroid/content/Intent;
    .restart local v1    # "playerName":Ljava/lang/String;
    .restart local v2    # "profile":Landroid/content/SharedPreferences;
    :cond_5
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 169
    :cond_6
    invoke-virtual {p4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    goto :goto_3
.end method

.method public static launchWithDiagnostics(Landroid/app/Activity;)V
    .locals 2
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 102
    const-string v0, "\u0627\u0644\u0645\u0633\u062a\u062e\u062f\u0645 \u0627\u062e\u062a\u0627\u0631 \u062a\u0634\u062e\u064a\u0635 \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629 \u0627\u0644\u0645\u062d\u0644\u064a\u0629"

    invoke-static {p0, v0}, Lcom/native/client/StartupDiagnostics;->beginSession(Landroid/content/Context;Ljava/lang/String;)V

    .line 103
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;ZLjava/io/File;)V

    .line 104
    return-void
.end method

.method public static launchWithModel(Landroid/app/Activity;Ljava/io/File;)V
    .locals 1
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "modelFile"    # Ljava/io/File;

    .prologue
    .line 44
    const/4 v0, 0x0

    invoke-static {p0, v0, p1}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;ZLjava/io/File;)V

    .line 45
    return-void
.end method

.method public static launchWithPlace(Landroid/app/Activity;Ljava/io/File;Z)V
    .locals 11
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "placeFile"    # Ljava/io/File;
    .param p2, "diagnosticsEnabled"    # Z

    .prologue
    const/4 v10, 0x0

    const/4 v6, 0x1

    const/4 v5, 0x0

    .line 48
    const-string v7, "\u062a\u0634\u063a\u064a\u0644 \u0645\u0644\u0641 \u0645\u0643\u0627\u0646 RBXL \u0645\u062d\u0644\u064a \u0643\u0627\u0645\u0644"

    invoke-static {p0, v7}, Lcom/native/client/StartupDiagnostics;->beginSession(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->isFile()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    move-result v7

    if-nez v7, :cond_1

    .line 50
    :cond_0
    const-string v5, "\u0645\u0644\u0641 \u0627\u0644\u0645\u0643\u0627\u0646 \u0627\u0644\u0645\u062d\u0644\u064a \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f \u0623\u0648 \u063a\u064a\u0631 \u0642\u0627\u0628\u0644 \u0644\u0644\u0642\u0631\u0627\u0621\u0629."

    invoke-static {p0, v5}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    .line 77
    :goto_0
    return-void

    .line 54
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v7, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    .line 55
    .local v2, "lowerName":Ljava/lang/String;
    const-string v7, ".rbxl"

    invoke-virtual {v2, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_2

    const-string v7, ".rbxlx"

    invoke-virtual {v2, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_4

    :cond_2
    move v4, v6

    .line 56
    .local v4, "supportedExtension":Z
    :goto_1
    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v0

    .line 57
    .local v0, "bytes":J
    if-eqz v4, :cond_3

    const-wide/16 v8, 0x0

    cmp-long v7, v0, v8

    if-lez v7, :cond_3

    const-wide/32 v8, 0x8000000

    cmp-long v7, v0, v8

    if-lez v7, :cond_5

    .line 58
    :cond_3
    const-string v5, "LOCAL_PLACE_VALIDATION_FAILED"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "name="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, ", bytes="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, ", extensionSupported="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    const-string v5, "\u0627\u062e\u062a\u0631 \u0645\u0644\u0641 \u0645\u0643\u0627\u0646 \u200e.rbxl \u0623\u0648 \u200e.rbxlx \u063a\u064a\u0631 \u0641\u0627\u0631\u063a \u0648\u0623\u0642\u0644 \u0645\u0646 128 \u0645\u064a\u063a\u0627\u0628\u0627\u064a\u062a."

    invoke-static {p0, v5}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto :goto_0

    .end local v0    # "bytes":J
    .end local v4    # "supportedExtension":Z
    :cond_4
    move v4, v5

    .line 55
    goto :goto_1

    .line 64
    .restart local v0    # "bytes":J
    .restart local v4    # "supportedExtension":Z
    :cond_5
    const-string v7, "LOCAL_PLACE_VALIDATED"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "bytes="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", path="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->getRuntimeProblem(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 66
    .local v3, "runtimeProblem":Ljava/lang/String;
    if-eqz v3, :cond_7

    .line 67
    const-string v5, "RUNTIME_CHECK"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u0641\u0634\u0644 \u0641\u062d\u0635 \u0627\u0644\u0645\u062a\u0637\u0644\u0628\u0627\u062a: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v5, v7}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    const-string v5, "\u0645\u0643\u062a\u0628\u0629 FMOD \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0646\u0633\u062e\u0629 \u0627\u062e\u062a\u0628\u0627\u0631 \u0635\u0627\u0645\u062a\u0629 \u0648\u0644\u064a\u0633\u062a \u0645\u0643\u062a\u0628\u0629 FMOD \u0623\u0635\u0644\u064a\u0629\u061b \u0623\u0648\u0642\u0641\u062a \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629."

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->isDebuggable(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_6

    .line 69
    invoke-static {p0, p1, p2, v10, v6}, Lcom/native/client/OfflineSampleLauncher;->showNoAudioTestConfirmation(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;Z)V

    goto/16 :goto_0

    .line 71
    :cond_6
    invoke-static {p0, v3}, Lcom/native/client/OfflineSampleLauncher;->showError(Landroid/app/Activity;Ljava/lang/String;)V

    goto/16 :goto_0

    .line 76
    :cond_7
    invoke-static {p0, p1, v5, p2, v10}, Lcom/native/client/OfflineSampleLauncher;->launchSample(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V

    goto/16 :goto_0
.end method

.method private static showError(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 406
    const-string v0, "STARTUP_STOPPED"

    invoke-static {v0, p1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 407
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 415
    :goto_0
    return-void

    .line 410
    :cond_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "\u062a\u0639\u0630\u0651\u0631 \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0639\u064a\u0646\u0629 \u0627\u0644\u0645\u062d\u0644\u064a\u0629"

    .line 411
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 412
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x104000a

    const/4 v2, 0x0

    .line 413
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 414
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    goto :goto_0
.end method

.method private static showNoAudioTestConfirmation(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;Z)V
    .locals 3
    .param p0, "activity"    # Landroid/app/Activity;
    .param p1, "target"    # Ljava/io/File;
    .param p2, "diagnosticsEnabled"    # Z
    .param p3, "modelFile"    # Ljava/io/File;
    .param p4, "selectedLocalPlace"    # Z

    .prologue
    .line 227
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 253
    :goto_0
    return-void

    .line 230
    :cond_0
    const-string v0, "CONFIRMATION"

    const-string v1, "\u0627\u0644\u0639\u064a\u0646\u0629 \u0633\u062a\u0639\u0645\u0644 \u0641\u064a \u0627\u062e\u062a\u0628\u0627\u0631 \u0631\u0633\u0648\u0645\u064a \u0635\u0627\u0645\u062a\u061b \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u062e\u062a\u064a\u0627\u0631 \u0627\u0644\u0645\u0633\u062a\u062e\u062f\u0645."

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "\u0627\u062e\u062a\u0628\u0627\u0631 \u0631\u0633\u0648\u0645\u064a \u0628\u0644\u0627 \u0635\u0648\u062a"

    .line 232
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    if-eqz p4, :cond_1

    const-string v0, "\u0645\u0643\u062a\u0628\u0629 \u0627\u0644\u0635\u0648\u062a \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 \u0627\u062e\u062a\u0628\u0627\u0631\u064a\u0629 \u0648\u0644\u064a\u0633\u062a FMOD. \u0627\u0644\u0645\u062a\u0627\u0628\u0639\u0629 \u0633\u062a\u0634\u063a\u0651\u0644 \u0645\u0644\u0641 \u0627\u0644\u0645\u0643\u0627\u0646 \u0627\u0644\u0645\u062d\u0644\u064a \u0627\u0644\u0630\u064a \u0627\u062e\u062a\u0631\u062a\u0647 \u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0627\u0644\u0631\u0633\u0648\u0645\u064a\u0627\u062a \u0641\u0642\u0637\u060c \u0645\u0646 \u062f\u0648\u0646 \u0635\u0648\u062a."

    .line 233
    :goto_1
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 236
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "\u0645\u062a\u0627\u0628\u0639\u0629 \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631"

    new-instance v2, Lcom/native/client/OfflineSampleLauncher$2;

    invoke-direct {v2, p0, p1, p2, p3}, Lcom/native/client/OfflineSampleLauncher$2;-><init>(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;)V

    .line 237
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Lcom/native/client/OfflineSampleLauncher$1;

    invoke-direct {v1}, Lcom/native/client/OfflineSampleLauncher$1;-><init>()V

    .line 246
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 252
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    goto :goto_0

    .line 232
    :cond_1
    const-string v0, "\u0645\u0643\u062a\u0628\u0629 \u0627\u0644\u0635\u0648\u062a \u0627\u0644\u0645\u0636\u0645\u0651\u0646\u0629 shim \u0627\u062e\u062a\u0628\u0627\u0631\u064a\u0629 \u0648\u0644\u064a\u0633\u062a FMOD. \u0627\u0644\u0645\u062a\u0627\u0628\u0639\u0629 \u0633\u062a\u0634\u063a\u0651\u0644 \u0633\u0627\u062d\u0629 Starfall \u0627\u0644\u0645\u062d\u0644\u064a\u0629 \u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0627\u0644\u0631\u0633\u0648\u0645\u064a\u0627\u062a \u0641\u0642\u0637\u060c \u0645\u0646 \u062f\u0648\u0646 \u0635\u0648\u062a\u061b \u0647\u0630\u0627 \u0644\u064a\u0633 \u0628\u0646\u0627\u0621\u064b \u0646\u0647\u0627\u0626\u064a\u064b\u0627."

    goto :goto_1
.end method

.method private static toHex([B)Ljava/lang/String;
    .locals 7
    .param p0, "bytes"    # [B

    .prologue
    .line 395
    const-string v4, "0123456789abcdef"

    invoke-virtual {v4}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    .line 396
    .local v0, "digits":[C
    new-instance v1, Ljava/lang/StringBuilder;

    array-length v4, p0

    mul-int/lit8 v4, v4, 0x2

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 397
    .local v1, "result":Ljava/lang/StringBuilder;
    array-length v5, p0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v5, :cond_0

    aget-byte v3, p0, v4

    .line 398
    .local v3, "value":B
    and-int/lit16 v2, v3, 0xff

    .line 399
    .local v2, "unsigned":I
    ushr-int/lit8 v6, v2, 0x4

    aget-char v6, v0, v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 400
    and-int/lit8 v6, v2, 0xf

    aget-char v6, v0, v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 397
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 402
    .end local v2    # "unsigned":I
    .end local v3    # "value":B
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    return-object v4
.end method
