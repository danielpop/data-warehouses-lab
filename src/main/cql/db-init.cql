create keyspace if not exists atlas with durable_writes = true
	and replication = {'class': 'org.apache.cassandra.locator.SimpleStrategy', 'replication_factor': '3'};

create table if not exists atlas.asset
(
	id text,
	name text,
	description text,
	system_time timestamp,
	attributes map<text, text>,
	primary key ((id), system_time)
)
with clustering order by (system_time desc);

create table if not exists atlas.data
(
	asset_id text,
	data_source_id text,
	business_date_year int,
	business_date date,
	system_time timestamp,
	values_blob map<text, blob>,
	values_boolean map<text, boolean>,
	values_double map<text, double>,
	values_int map<text, int>,
	values_text map<text, text>,
	values_timestamp map<text, timestamp>,
	primary key ((asset_id, data_source_id, business_date_year), business_date, system_time)
)
with clustering order by (business_date desc, system_time desc);

create table if not exists atlas.data_source
(
	id text,
	system_time timestamp,
	attributes set<text>,
	description text,
	name text,
	primary key ((id), system_time)
)
with clustering order by (system_time desc);

