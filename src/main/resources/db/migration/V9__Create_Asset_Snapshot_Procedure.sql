CREATE OR REPLACE PROCEDURE sp_generate_asset_snapshots()
LANGUAGE plpgsql
AS
$$
BEGIN

    INSERT INTO pf_asset_snapshot
    (
        uuid,
        asset_id,
        snapshot_date,
        balance,
        created_at,
        updated_at,
        created_by,
        updated_by
    )
    SELECT
        gen_random_uuid(),
        a.id,
        CURRENT_DATE,
        COALESCE
        (
            (
                SELECT s.balance
                FROM pf_asset_snapshot s
                WHERE s.asset_id = a.id
                ORDER BY s.snapshot_date DESC
                LIMIT 1
            ),
            0
        ),
        NOW(),
        NOW(),
        'SYSTEM',
        'SYSTEM'
    FROM pf_asset a
    WHERE a.deleted = FALSE
      AND NOT EXISTS
      (
          SELECT 1
          FROM pf_asset_snapshot s
          WHERE s.asset_id = a.id
            AND s.snapshot_date = CURRENT_DATE
      );

END;
$$;