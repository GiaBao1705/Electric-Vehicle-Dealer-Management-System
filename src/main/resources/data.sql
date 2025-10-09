-- Seed roles
INSERT INTO roles (
    id,
    code,
    name,
    description,
    is_active,
    created_date,
    last_modified_date
)
VALUES (
           nextval('hibernate_sequence'),
           'ADMIN',
           'Administrator',
           'Administrator role with full permissions',
           TRUE,
           now(),
           now()
       )
ON CONFLICT (code) DO NOTHING;

INSERT INTO roles (
    id,
    code,
    name,
    description,
    is_active,
    created_date,
    last_modified_date
)
VALUES (
           nextval('hibernate_sequence'),
           'EVM_STAFF',
           'EVM Staff',
           'EVM staff role',
           TRUE,
           now(),
           now()
       )
ON CONFLICT (code) DO NOTHING;

INSERT INTO roles (
    id,
    code,
    name,
    description,
    is_active,
    created_date,
    last_modified_date
)
VALUES (
           nextval('hibernate_sequence'),
           'DEALER_STAFF',
           'Staff',
           'Standard staff role',
           TRUE,
           now(),
           now()
       )
    ON CONFLICT (code) DO NOTHING;

INSERT INTO roles (
    id,
    code,
    name,
    description,
    is_active,
    created_date,
    last_modified_date
)
VALUES (
           nextval('hibernate_sequence'),
           'DEALER_MANAGER',
           'Dealer Manager',
           'Dealer Manager has permissions to manage dealer operations',
           TRUE,
           now(),
           now()
       )
    ON CONFLICT (code) DO NOTHING;

-- Seed accounts (bcrypt hash via pgcrypto)
-- Note: "password" is the column name from JPA (@Column(name="password"))
INSERT INTO accounts (
    id,
    email,
    username,
    "password",
    phone_number,
    is_active,
    create_at,
    update_at
)
VALUES (
           uuid_generate_v4 (),
           'admin@evm.local',
           'admin',
           crypt ('Admin#123', gen_salt ('bf', 10)),
           '+10000000001',
           TRUE,
           now(),
           now()
       )
ON CONFLICT (email) DO NOTHING;

INSERT INTO accounts (
    id,
    email,
    username,
    "password",
    phone_number,
    is_active,
    create_at,
    update_at
)
VALUES (
           uuid_generate_v4 (),
           'staff@evm.local',
           'staffevm',
           crypt ('Evm#123', gen_salt ('bf', 10)),
           '+10000000002',
           TRUE,
           now(),
           now()
       )
    ON CONFLICT (email) DO NOTHING;

INSERT INTO accounts (
    id,
    email,
    username,
    "password",
    phone_number,
    is_active,
    create_at,
    update_at
)
VALUES (
           uuid_generate_v4 (),
           'staff@dealer.local',
           'staffdealer',
           crypt ('Dealer#123', gen_salt ('bf', 10)),
           '+10000000003',
           TRUE,
           now(),
           now()
       )
ON CONFLICT (email) DO NOTHING;

INSERT INTO accounts (
    id,
    email,
    username,
    "password",
    phone_number,
    is_active,
    create_at,
    update_at
)
VALUES (
           uuid_generate_v4 (),
           'manager@dealer.local',
           'manager',
           crypt ('Dealer#123', gen_salt ('bf', 10)),
           '+10000000004',
           TRUE,
           now(),
           now()
       )
    ON CONFLICT (email) DO NOTHING;

-- Link accounts to roles (idempotent)
INSERT INTO account_roles (
    id,
    account_id,
    role_id,
    is_active,
    create_at,
    update_at
)
SELECT uuid_generate_v4 (),
       a.id,
       r.id,
       TRUE,
       now(),
       now()
FROM accounts a,
     roles r
WHERE a.email = 'admin@evm.local'
  AND r.code = 'ADMIN'
  AND NOT EXISTS (
    SELECT 1
    FROM account_roles ar
    WHERE ar.account_id = a.id
      AND ar.role_id = r.id
);

INSERT INTO account_roles (
    id,
    account_id,
    role_id,
    is_active,
    create_at,
    update_at
)
SELECT uuid_generate_v4 (),
       a.id,
       r.id,
       TRUE,
       now(),
       now()
FROM accounts a,
     roles r
WHERE a.email = 'staff@evm.local'
  AND r.code = 'EVM_STAFF'
  AND NOT EXISTS (
    SELECT 1
    FROM account_roles ar
    WHERE ar.account_id = a.id
      AND ar.role_id = r.id
);

INSERT INTO account_roles (
    id,
    account_id,
    role_id,
    is_active,
    create_at,
    update_at
)
SELECT uuid_generate_v4 (),
       a.id,
       r.id,
       TRUE,
       now(),
       now()
FROM accounts a,
     roles r
WHERE a.email = 'staff@dealer.local'
  AND r.code = 'DEALER_STAFF'
  AND NOT EXISTS (
    SELECT 1
    FROM account_roles ar
    WHERE ar.account_id = a.id
      AND ar.role_id = r.id
);

INSERT INTO account_roles (
    id,
    account_id,
    role_id,
    is_active,
    create_at,
    update_at
)
SELECT uuid_generate_v4 (),
       a.id,
       r.id,
       TRUE,
       now(),
       now()
FROM accounts a,
     roles r
WHERE a.email = 'manager@dealer.local'
  AND r.code = 'DEALER_MANAGER'
  AND NOT EXISTS (
    SELECT 1
    FROM account_roles ar
    WHERE ar.account_id = a.id
      AND ar.role_id = r.id
);
