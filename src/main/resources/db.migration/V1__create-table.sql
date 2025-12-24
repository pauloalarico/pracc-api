create table tskflow_tasks(
    id UUID default uuid_generate_v4(),
    nm_title varchar(255) not null,
    nm_description varchar(255) not null,
    cd_status varchar(255) not null,
    cd_priority varchar(255) not null,
    dt_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP not null,
    dt_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dt_completed TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    primary key(id)
);
